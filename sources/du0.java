// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class du0 extends d01 {
    public final int R1;
    public final String S1;
    public o4f T1;
    public final au0 U1;
    public boolean V1;
    public boolean W1;
    public final p X1;
    public int Y1;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    public du0(Context context, int i, long j, xcd xcdVar, File file, j2d j2dVar, wie wieVar, sv0 sv0Var, p pVar) {
        super(context, (e) null, false, false, wieVar);
        ?? r11;
        int i2;
        cu0 U0;
        String str;
        String absolutePath;
        boolean z;
        char c;
        TLRPC.TL_document tL_document;
        TLRPC.TL_photo tL_photo;
        int i3;
        TLRPC.TL_photo tL_photo2;
        this.V1 = false;
        this.W1 = false;
        this.R1 = i;
        this.S1 = n6f.r(gj7.w1(i).b2(Long.valueOf(j)));
        this.X1 = pVar;
        P0();
        this.B1 = nm.M(4.0f);
        this.C1 = nm.M(-10.0f);
        frb frbVar = xcdVar.result;
        if (file != null && file.exists() && j2dVar == null) {
            str = frbVar.type;
            absolutePath = file.getAbsolutePath();
            str.getClass();
            z = true;
            switch (str) {
                case "sticker":
                case "gif":
                case "file":
                case "audio":
                case "video":
                case "voice":
                    TLRPC.TL_document tL_document2 = new TLRPC.TL_document();
                    tL_document2.id = 0L;
                    tL_document2.size = 0L;
                    tL_document2.dc_id = 0;
                    tL_document2.mime_type = frbVar.content.mime_type;
                    tL_document2.file_reference = new byte[0];
                    tL_document2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_document2.attributes.add(tL_documentAttributeFilename);
                    switch (str.hashCode()) {
                        case -1890252483:
                            if (str.equals("sticker")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case 102340:
                            if (str.equals("gif")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3143036:
                            if (str.equals("file")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 93166550:
                            if (str.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 112202875:
                            if (str.equals(MediaStreamTrack.VIDEO_TRACK_KIND)) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 112386354:
                            if (str.equals("voice")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                            tL_documentAttributeSticker.alt = "";
                            tL_documentAttributeSticker.stickerset = new e8c();
                            tL_document2.attributes.add(tL_documentAttributeSticker);
                            TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                            int[] l1 = xa7.l1(frbVar);
                            tL_documentAttributeImageSize.w = l1[0];
                            tL_documentAttributeImageSize.h = l1[1];
                            tL_document2.attributes.add(tL_documentAttributeImageSize);
                            tL_documentAttributeFilename.file_name = "sticker.webp";
                            try {
                                if (frbVar.thumb != null) {
                                    Bitmap H = xt5.H(new File(og4.B(4), Utilities.a(frbVar.thumb.url) + "." + xt5.x(frbVar.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H != null) {
                                        TLRPC.PhotoSize V = xt5.V(H, 90.0f, 90.0f, 55, false);
                                        if (V != null) {
                                            tL_document2.thumbs.add(V);
                                            tL_document2.flags |= 1;
                                        }
                                        H.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                tg4.g(th, true);
                                break;
                            }
                            break;
                        case 1:
                            tL_documentAttributeFilename.file_name = "animation.gif";
                            if (!absolutePath.endsWith("mp4")) {
                                tL_document2.mime_type = "image/gif";
                                break;
                            } else {
                                tL_document2.mime_type = "video/mp4";
                                tL_document2.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                break;
                            }
                        case 2:
                            int lastIndexOf = frbVar.content.mime_type.lastIndexOf(47);
                            if (lastIndexOf == -1) {
                                tL_documentAttributeFilename.file_name = "file";
                                break;
                            } else {
                                tL_documentAttributeFilename.file_name = "file.".concat(frbVar.content.mime_type.substring(lastIndexOf + 1));
                                break;
                            }
                        case 3:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio.duration = xa7.k1(frbVar);
                            tL_documentAttributeAudio.title = frbVar.title;
                            int i4 = tL_documentAttributeAudio.flags;
                            tL_documentAttributeAudio.flags = i4 | 1;
                            String str2 = frbVar.description;
                            if (str2 != null) {
                                tL_documentAttributeAudio.performer = str2;
                                tL_documentAttributeAudio.flags = i4 | 3;
                            }
                            tL_documentAttributeFilename.file_name = "audio.mp3";
                            tL_document2.attributes.add(tL_documentAttributeAudio);
                            break;
                        case 4:
                            tL_documentAttributeFilename.file_name = "video.mp4";
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                            int[] l12 = xa7.l1(frbVar);
                            tL_documentAttributeVideo.w = l12[0];
                            tL_documentAttributeVideo.h = l12[1];
                            tL_documentAttributeVideo.duration = xa7.k1(frbVar);
                            tL_documentAttributeVideo.supports_streaming = true;
                            tL_document2.attributes.add(tL_documentAttributeVideo);
                            try {
                                if (frbVar.thumb != null) {
                                    Bitmap H2 = xt5.H(new File(og4.B(4), Utilities.a(frbVar.thumb.url) + "." + xt5.x(frbVar.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H2 != null) {
                                        TLRPC.PhotoSize V2 = xt5.V(H2, 90.0f, 90.0f, 55, false);
                                        if (V2 != null) {
                                            tL_document2.thumbs.add(V2);
                                            tL_document2.flags |= 1;
                                        }
                                        H2.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th2) {
                                tg4.g(th2, true);
                                break;
                            }
                            break;
                        case 5:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio2.duration = xa7.k1(frbVar);
                            tL_documentAttributeAudio2.voice = true;
                            tL_documentAttributeFilename.file_name = "audio.ogg";
                            tL_document2.attributes.add(tL_documentAttributeAudio2);
                            break;
                    }
                    if (tL_documentAttributeFilename.file_name == null) {
                        tL_documentAttributeFilename.file_name = "file";
                    }
                    if (tL_document2.mime_type == null) {
                        tL_document2.mime_type = "application/octet-stream";
                    }
                    if (tL_document2.thumbs.isEmpty()) {
                        TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                        int[] l13 = xa7.l1(frbVar);
                        tL_photoSize.w = l13[0];
                        z = true;
                        tL_photoSize.h = l13[1];
                        tL_photoSize.size = 0;
                        tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
                        tL_photoSize.type = "x";
                        tL_document2.thumbs.add(tL_photoSize);
                        tL_document2.flags |= 1;
                    } else {
                        z = true;
                    }
                    tL_document = tL_document2;
                    tL_photo = null;
                    break;
                case "photo":
                    if (file.exists()) {
                        i3 = 0;
                        tL_photo2 = vfa.B(i).z(absolutePath, null, false);
                    } else {
                        i3 = 0;
                        tL_photo2 = null;
                    }
                    if (tL_photo2 == null) {
                        tL_photo2 = new TLRPC.TL_photo();
                        tL_photo2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                        tL_photo2.file_reference = new byte[i3];
                        TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                        int[] l14 = xa7.l1(frbVar);
                        tL_photoSize2.w = l14[i3];
                        tL_photoSize2.h = l14[1];
                        tL_photoSize2.size = 1;
                        tL_photoSize2.location = new TLRPC.TL_fileLocationUnavailable();
                        tL_photoSize2.type = "x";
                        tL_photo2.sizes.add(tL_photoSize2);
                    }
                    tL_photo = tL_photo2;
                    tL_document = null;
                    z = true;
                    break;
                default:
                    tL_photo = null;
                    tL_document = null;
                    break;
            }
            i2 = i;
            r11 = z;
            U0 = U0(i2, j, frbVar, tL_photo, tL_document, null);
        } else {
            r11 = 1;
            i2 = i;
            U0 = U0(i2, j, frbVar, null, null, j2dVar);
        }
        cu0 cu0Var = U0;
        om1 om1Var = new om1(wieVar, context, false);
        om1Var.setDelegate(new chi((byte) 14));
        om1Var.setCustomText(ki6.M0(2131752922, null));
        zt0 zt0Var = new zt0(context, i2, (byte) 0);
        zt0Var.setDelegate(new kl2((byte) 15));
        zt0Var.N3(cu0Var, null, false, false, false, false);
        LinearLayout j2 = g59.j(context, r11);
        j2.addView(om1Var, nqh.o(-1, -2));
        j2.addView(zt0Var, nqh.o(-1, -2));
        au0 au0Var = new au0(context, null, (byte) 0);
        this.U1 = au0Var;
        au0Var.O(av8.d(null, i2, j, aje.I.o()));
        au0Var.addView(j2, nqh.d(-1, -1.0f, yv7.D1, 4.0f, 8.0f, 4.0f, 8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        v61 h = emb.h(24, wieVar, context, r11);
        h.i(ki6.M0(2131752921, null), false, r11);
        h.setOnClickListener(new xt0(this, xcdVar, pVar, i2, j, sv0Var));
        frameLayout.addView(h, nqh.d(-1, 48.0f, yv7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.addView(frameLayout, nqh.f(-2.0f, -1, 87, i5, 0, i5, 0));
        kf9 kf9Var = this.m1;
        int i6 = this.v0;
        kf9Var.setPadding(i6, 0, i6, nm.M(68.0f) + r11);
        this.m1.z1();
        int i7 = aje.U6;
        p0(aje.u0(i7, this.K0));
        F(i7);
        this.T1.O(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [org.telegram.tgnet.TLRPC$Photo] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.tgnet.TLRPC$TL_document] */
    /* JADX WARN: Type inference failed for: r9v1, types: [org.telegram.tgnet.TLRPC$Document] */
    /* JADX WARN: Type inference failed for: r9v2, types: [org.telegram.tgnet.TLRPC$Document] */
    public static cu0 U0(int i, long j, frb frbVar, TLRPC.TL_photo tL_photo, TLRPC.TL_document tL_document, j2d j2dVar) {
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.TL_photo tL_photo2 = tL_photo;
        if (tL_photo == null) {
            tL_photo2 = frbVar.photo;
        }
        if (tL_document == 0) {
            tL_document = frbVar.document;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.out = false;
        tL_message.flags |= 2048;
        tL_message.via_bot_id = j;
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.peer_id = gj7.w1(i).C1(b6f.h(i).e());
        tL_message.from_id = gj7.w1(i).C1(b6f.h(i).e());
        tqb tqbVar = frbVar.send_message;
        if (tqbVar != null) {
            if (tqbVar instanceof drb) {
                drb drbVar = (drb) tqbVar;
                tL_message.message = drbVar.message;
                tL_message.entities = drbVar.entities;
            } else if (tqbVar instanceof vqb) {
                vqb vqbVar = (vqb) tqbVar;
                TLRPC.TL_messageMediaContact tL_messageMediaContact = new TLRPC.TL_messageMediaContact();
                tL_messageMediaContact.phone_number = vqbVar.phone_number;
                tL_messageMediaContact.first_name = vqbVar.first_name;
                tL_messageMediaContact.last_name = vqbVar.last_name;
                tL_messageMediaContact.vcard = vqbVar.vcard;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaContact;
            } else if (tqbVar instanceof wqb) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = ((wqb) tqbVar).geo;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaGeo;
            } else if (tqbVar instanceof arb) {
                arb arbVar = (arb) tqbVar;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                tL_messageMediaVenue.geo = arbVar.geo;
                tL_messageMediaVenue.title = arbVar.title;
                tL_messageMediaVenue.address = arbVar.address;
                tL_messageMediaVenue.venue_id = arbVar.venue_id;
                tL_messageMediaVenue.provider = arbVar.venue_type;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaVenue;
            } else if (tqbVar instanceof uqb) {
                uqb uqbVar = (uqb) tqbVar;
                tL_message.message = uqbVar.message;
                if (TLObject.hasFlag(uqbVar.flags, 2)) {
                    tL_message.flags |= 128;
                    tL_message.entities = uqbVar.entities;
                }
            } else if (tqbVar instanceof zqb) {
                zqb zqbVar = (zqb) tqbVar;
                TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
                tL_messageMediaInvoice.shipping_address_requested = zqbVar.shipping_address_requested;
                tL_messageMediaInvoice.test = zqbVar.test;
                tL_messageMediaInvoice.title = zqbVar.title;
                tL_messageMediaInvoice.description = zqbVar.description;
                if (TLObject.hasFlag(zqbVar.flags, 1)) {
                    tL_messageMediaInvoice.flags |= 128;
                    tL_messageMediaInvoice.webPhoto = zqbVar.photo;
                }
                tL_messageMediaInvoice.currency = zqbVar.currency;
                tL_messageMediaInvoice.total_amount = zqbVar.total_amount;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaInvoice;
            } else if (tqbVar instanceof brb) {
                brb brbVar = (brb) tqbVar;
                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                tL_messageMediaWebPage.force_large_media = brbVar.force_large_media;
                tL_messageMediaWebPage.force_small_media = brbVar.force_small_media;
                tL_messageMediaWebPage.manual = brbVar.manual;
                tL_messageMediaWebPage.safe = brbVar.safe;
                tL_message.invert_media = brbVar.invert_media;
                tL_message.message = brbVar.message;
                if (j2dVar != null) {
                    tL_messageMediaWebPage.webpage = j2dVar;
                } else {
                    k2d k2dVar = new k2d();
                    if (TLObject.hasFlag(brbVar.flags, 2)) {
                        tL_message.flags |= 128;
                        tL_message.entities = brbVar.entities;
                    }
                    String str = brbVar.url;
                    k2dVar.display_url = str;
                    k2dVar.url = str;
                    tL_messageMediaWebPage.webpage = k2dVar;
                }
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaWebPage;
            } else if (tqbVar instanceof crb) {
                tL_message.flags2 |= TLObject.FLAG_13;
                tL_message.rich_message = ((crb) tqbVar).rich_message;
            } else if (tqbVar instanceof erb) {
                erb erbVar = (erb) tqbVar;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
                tL_messageMediaWidget.width = erbVar.width;
                tL_messageMediaWidget.height = erbVar.height;
                tL_messageMediaWidget.payload = erbVar.payload;
                tL_messageMediaWidget.public_data = erbVar.public_data;
                tL_messageMediaWidget.public_data_hash = erbVar.public_data_hash;
                tL_messageMediaWidget.chat_data = erbVar.chat_data;
                tL_messageMediaWidget.widget_id = erbVar.widget_id;
                tL_message.message = erbVar.message;
                tL_message.entities = erbVar.entities;
                tL_message.invert_media = erbVar.invert_media;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaWidget;
            }
        }
        boolean z = frbVar.send_message instanceof erb;
        if (tL_photo2 != null) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
            tL_messageMediaPhoto.photo = tL_photo2;
            tL_message.flags |= 512;
            tL_message.media = tL_messageMediaPhoto;
        } else if (tL_document != 0) {
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_messageMediaDocument.flags |= 1;
            tL_messageMediaDocument.voice = "voice".equalsIgnoreCase(frbVar.type);
            tL_messageMediaDocument.round = "round".equalsIgnoreCase(frbVar.type);
            tL_messageMediaDocument.document = tL_document;
            tL_message.flags |= 512;
            tL_message.media = tL_messageMediaDocument;
        }
        tqb tqbVar2 = frbVar.send_message;
        if (tqbVar2 != null && (replyMarkup = tqbVar2.reply_markup) != null) {
            tL_message.flags |= 64;
            tL_message.reply_markup = replyMarkup;
        }
        return new cu0(i, tL_message, z, frbVar);
    }

    public static void V0(Context context, int i, long j, String str, wie wieVar, sv0 sv0Var, p pVar) {
        ze zeVar = new ze(3, null, context);
        zeVar.r(500L);
        nzd nzdVar = new nzd();
        nzdVar.bot = gj7.w1(i).s1(j);
        nzdVar.id = str;
        ConnectionsManager.getInstance(i).sendRequest(nzdVar, new rt0(i, zeVar, context, j, wieVar, sv0Var, pVar));
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.R1, 0, true, new d(this, (byte) 17), this.K0);
        this.T1 = o4fVar;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return ki6.M0(2131752924, null);
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        if (this.V1 || this.W1) {
            return;
        }
        this.W1 = true;
        p pVar = this.X1;
        if (pVar != null) {
            pVar.a("USER_DECLINED", null);
        }
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            int u0 = aje.u0(aje.U6, this.K0);
            if (u0 != this.Y1) {
                this.Y1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kf9 kf9Var = this.m1;
        kf9Var.B0(Math.max((kf9Var.getAdapter() == null ? 0 : kf9Var.getAdapter().b()) - 1, 0));
    }
}
