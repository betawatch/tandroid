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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class du0 extends d01 {
    public final int R1;
    public final String S1;
    public f8f T1;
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
    public du0(Context context, int i, long j, qfd qfdVar, File file, d5d d5dVar, ule uleVar, sv0 sv0Var, p pVar) {
        super(context, (e) null, false, false, uleVar);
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
        this.S1 = faf.r(mk7.w1(i).b2(Long.valueOf(j)));
        this.X1 = pVar;
        P0();
        this.B1 = nm.M(4.0f);
        this.C1 = nm.M(-10.0f);
        ntb ntbVar = qfdVar.result;
        if (file != null && file.exists() && d5dVar == null) {
            str = ntbVar.type;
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
                    tL_document2.mime_type = ntbVar.content.mime_type;
                    tL_document2.file_reference = new byte[0];
                    tL_document2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                    x0c x0cVar = new x0c();
                    tL_document2.attributes.add(x0cVar);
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
                            a1c a1cVar = new a1c();
                            a1cVar.alt = "";
                            a1cVar.stickerset = new vac();
                            tL_document2.attributes.add(a1cVar);
                            z0c z0cVar = new z0c();
                            int[] l1 = dc7.l1(ntbVar);
                            z0cVar.w = l1[0];
                            z0cVar.h = l1[1];
                            tL_document2.attributes.add(z0cVar);
                            x0cVar.file_name = "sticker.webp";
                            try {
                                if (ntbVar.thumb != null) {
                                    Bitmap H = zt5.H(new File(pg4.B(4), Utilities.a(ntbVar.thumb.url) + "." + zt5.x(ntbVar.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H != null) {
                                        TLRPC.PhotoSize V = zt5.V(H, 90.0f, 90.0f, 55, false);
                                        if (V != null) {
                                            tL_document2.thumbs.add(V);
                                            tL_document2.flags |= 1;
                                        }
                                        H.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                ug4.g(th, true);
                                break;
                            }
                            break;
                        case 1:
                            x0cVar.file_name = "animation.gif";
                            if (!absolutePath.endsWith("mp4")) {
                                tL_document2.mime_type = "image/gif";
                                break;
                            } else {
                                tL_document2.mime_type = "video/mp4";
                                tL_document2.attributes.add(new v0c());
                                break;
                            }
                        case 2:
                            int lastIndexOf = ntbVar.content.mime_type.lastIndexOf(47);
                            if (lastIndexOf == -1) {
                                x0cVar.file_name = "file";
                                break;
                            } else {
                                x0cVar.file_name = "file.".concat(ntbVar.content.mime_type.substring(lastIndexOf + 1));
                                break;
                            }
                        case 3:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio.duration = dc7.k1(ntbVar);
                            tL_documentAttributeAudio.title = ntbVar.title;
                            int i4 = tL_documentAttributeAudio.flags;
                            tL_documentAttributeAudio.flags = i4 | 1;
                            String str2 = ntbVar.description;
                            if (str2 != null) {
                                tL_documentAttributeAudio.performer = str2;
                                tL_documentAttributeAudio.flags = i4 | 3;
                            }
                            x0cVar.file_name = "audio.mp3";
                            tL_document2.attributes.add(tL_documentAttributeAudio);
                            break;
                        case 4:
                            x0cVar.file_name = "video.mp4";
                            b1c b1cVar = new b1c();
                            int[] l12 = dc7.l1(ntbVar);
                            b1cVar.w = l12[0];
                            b1cVar.h = l12[1];
                            b1cVar.duration = dc7.k1(ntbVar);
                            b1cVar.supports_streaming = true;
                            tL_document2.attributes.add(b1cVar);
                            try {
                                if (ntbVar.thumb != null) {
                                    Bitmap H2 = zt5.H(new File(pg4.B(4), Utilities.a(ntbVar.thumb.url) + "." + zt5.x(ntbVar.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H2 != null) {
                                        TLRPC.PhotoSize V2 = zt5.V(H2, 90.0f, 90.0f, 55, false);
                                        if (V2 != null) {
                                            tL_document2.thumbs.add(V2);
                                            tL_document2.flags |= 1;
                                        }
                                        H2.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th2) {
                                ug4.g(th2, true);
                                break;
                            }
                            break;
                        case 5:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio2.duration = dc7.k1(ntbVar);
                            tL_documentAttributeAudio2.voice = true;
                            x0cVar.file_name = "audio.ogg";
                            tL_document2.attributes.add(tL_documentAttributeAudio2);
                            break;
                    }
                    if (x0cVar.file_name == null) {
                        x0cVar.file_name = "file";
                    }
                    if (tL_document2.mime_type == null) {
                        tL_document2.mime_type = "application/octet-stream";
                    }
                    if (tL_document2.thumbs.isEmpty()) {
                        TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                        int[] l13 = dc7.l1(ntbVar);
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
                        tL_photo2 = oha.B(i).z(absolutePath, null, false);
                    } else {
                        i3 = 0;
                        tL_photo2 = null;
                    }
                    if (tL_photo2 == null) {
                        tL_photo2 = new TLRPC.TL_photo();
                        tL_photo2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                        tL_photo2.file_reference = new byte[i3];
                        TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                        int[] l14 = dc7.l1(ntbVar);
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
            U0 = U0(i2, j, ntbVar, tL_photo, tL_document, null);
        } else {
            r11 = 1;
            i2 = i;
            U0 = U0(i2, j, ntbVar, null, null, d5dVar);
        }
        cu0 cu0Var = U0;
        pm1 pm1Var = new pm1(uleVar, context, false);
        pm1Var.setDelegate(new wki((byte) 14));
        pm1Var.setCustomText(fj6.M0(2131752922, null));
        zt0 zt0Var = new zt0(context, i2, (byte) 0);
        zt0Var.setDelegate(new ll2((byte) 15));
        zt0Var.P3(cu0Var, null, false, false, false, false);
        LinearLayout j2 = y69.j(context, r11);
        j2.addView(pm1Var, euh.o(-1, -2));
        j2.addView(zt0Var, euh.o(-1, -2));
        au0 au0Var = new au0(context, null, (byte) 0);
        this.U1 = au0Var;
        au0Var.O(tw8.d(null, i2, j, yle.I.o()));
        au0Var.addView(j2, euh.d(-1, -1.0f, ex7.D1, 4.0f, 8.0f, 4.0f, 8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        w61 h = mob.h(24, uleVar, context, r11);
        h.i(fj6.M0(2131752921, null), false, r11);
        h.setOnClickListener(new xt0(this, qfdVar, pVar, i2, j, sv0Var));
        frameLayout.addView(h, euh.d(-1, 48.0f, ex7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.addView(frameLayout, euh.f(-2.0f, -1, 87, i5, 0, i5, 0));
        ch9 ch9Var = this.m1;
        int i6 = this.v0;
        ch9Var.setPadding(i6, 0, i6, nm.M(68.0f) + r11);
        this.m1.z1();
        int i7 = yle.U6;
        p0(yle.u0(i7, this.K0));
        F(i7);
        this.T1.O(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [org.telegram.tgnet.TLRPC$Photo] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.tgnet.TLRPC$TL_document] */
    /* JADX WARN: Type inference failed for: r9v1, types: [org.telegram.tgnet.TLRPC$Document] */
    /* JADX WARN: Type inference failed for: r9v2, types: [org.telegram.tgnet.TLRPC$Document] */
    public static cu0 U0(int i, long j, ntb ntbVar, TLRPC.TL_photo tL_photo, TLRPC.TL_document tL_document, d5d d5dVar) {
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.TL_photo tL_photo2 = tL_photo;
        if (tL_photo == null) {
            tL_photo2 = ntbVar.photo;
        }
        if (tL_document == 0) {
            tL_document = ntbVar.document;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.out = false;
        tL_message.flags |= 2048;
        tL_message.via_bot_id = j;
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.peer_id = mk7.w1(i).C1(t9f.h(i).e());
        tL_message.from_id = mk7.w1(i).C1(t9f.h(i).e());
        btb btbVar = ntbVar.send_message;
        if (btbVar != null) {
            if (btbVar instanceof ltb) {
                ltb ltbVar = (ltb) btbVar;
                tL_message.message = ltbVar.message;
                tL_message.entities = ltbVar.entities;
            } else if (btbVar instanceof dtb) {
                dtb dtbVar = (dtb) btbVar;
                TLRPC.TL_messageMediaContact tL_messageMediaContact = new TLRPC.TL_messageMediaContact();
                tL_messageMediaContact.phone_number = dtbVar.phone_number;
                tL_messageMediaContact.first_name = dtbVar.first_name;
                tL_messageMediaContact.last_name = dtbVar.last_name;
                tL_messageMediaContact.vcard = dtbVar.vcard;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaContact;
            } else if (btbVar instanceof etb) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = ((etb) btbVar).geo;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaGeo;
            } else if (btbVar instanceof itb) {
                itb itbVar = (itb) btbVar;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                tL_messageMediaVenue.geo = itbVar.geo;
                tL_messageMediaVenue.title = itbVar.title;
                tL_messageMediaVenue.address = itbVar.address;
                tL_messageMediaVenue.venue_id = itbVar.venue_id;
                tL_messageMediaVenue.provider = itbVar.venue_type;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaVenue;
            } else if (btbVar instanceof ctb) {
                ctb ctbVar = (ctb) btbVar;
                tL_message.message = ctbVar.message;
                if (TLObject.hasFlag(ctbVar.flags, 2)) {
                    tL_message.flags |= 128;
                    tL_message.entities = ctbVar.entities;
                }
            } else if (btbVar instanceof htb) {
                htb htbVar = (htb) btbVar;
                TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
                tL_messageMediaInvoice.shipping_address_requested = htbVar.shipping_address_requested;
                tL_messageMediaInvoice.test = htbVar.test;
                tL_messageMediaInvoice.title = htbVar.title;
                tL_messageMediaInvoice.description = htbVar.description;
                if (TLObject.hasFlag(htbVar.flags, 1)) {
                    tL_messageMediaInvoice.flags |= 128;
                    tL_messageMediaInvoice.webPhoto = htbVar.photo;
                }
                tL_messageMediaInvoice.currency = htbVar.currency;
                tL_messageMediaInvoice.total_amount = htbVar.total_amount;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaInvoice;
            } else if (btbVar instanceof jtb) {
                jtb jtbVar = (jtb) btbVar;
                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                tL_messageMediaWebPage.force_large_media = jtbVar.force_large_media;
                tL_messageMediaWebPage.force_small_media = jtbVar.force_small_media;
                tL_messageMediaWebPage.manual = jtbVar.manual;
                tL_messageMediaWebPage.safe = jtbVar.safe;
                tL_message.invert_media = jtbVar.invert_media;
                tL_message.message = jtbVar.message;
                if (d5dVar != null) {
                    tL_messageMediaWebPage.webpage = d5dVar;
                } else {
                    e5d e5dVar = new e5d();
                    if (TLObject.hasFlag(jtbVar.flags, 2)) {
                        tL_message.flags |= 128;
                        tL_message.entities = jtbVar.entities;
                    }
                    String str = jtbVar.url;
                    e5dVar.display_url = str;
                    e5dVar.url = str;
                    tL_messageMediaWebPage.webpage = e5dVar;
                }
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaWebPage;
            } else if (btbVar instanceof ktb) {
                tL_message.flags2 |= TLObject.FLAG_13;
                tL_message.rich_message = ((ktb) btbVar).rich_message;
            } else if (btbVar instanceof mtb) {
                mtb mtbVar = (mtb) btbVar;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
                tL_messageMediaWidget.width = mtbVar.width;
                tL_messageMediaWidget.height = mtbVar.height;
                tL_messageMediaWidget.payload = mtbVar.payload;
                tL_messageMediaWidget.public_data = mtbVar.public_data;
                tL_messageMediaWidget.public_data_hash = mtbVar.public_data_hash;
                tL_messageMediaWidget.chat_data = mtbVar.chat_data;
                tL_messageMediaWidget.widget_id = mtbVar.widget_id;
                tL_message.message = mtbVar.message;
                tL_message.entities = mtbVar.entities;
                tL_message.invert_media = mtbVar.invert_media;
                tL_message.flags |= 512;
                tL_message.media = tL_messageMediaWidget;
            }
        }
        boolean z = ntbVar.send_message instanceof mtb;
        if (tL_photo2 != null) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
            tL_messageMediaPhoto.photo = tL_photo2;
            tL_message.flags |= 512;
            tL_message.media = tL_messageMediaPhoto;
        } else if (tL_document != 0) {
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_messageMediaDocument.flags |= 1;
            tL_messageMediaDocument.voice = "voice".equalsIgnoreCase(ntbVar.type);
            tL_messageMediaDocument.round = "round".equalsIgnoreCase(ntbVar.type);
            tL_messageMediaDocument.document = tL_document;
            tL_message.flags |= 512;
            tL_message.media = tL_messageMediaDocument;
        }
        btb btbVar2 = ntbVar.send_message;
        if (btbVar2 != null && (replyMarkup = btbVar2.reply_markup) != null) {
            tL_message.flags |= 64;
            tL_message.reply_markup = replyMarkup;
        }
        return new cu0(i, tL_message, z, ntbVar);
    }

    public static void V0(Context context, int i, long j, String str, ule uleVar, sv0 sv0Var, p pVar) {
        ze zeVar = new ze(3, null, context);
        zeVar.r(500L);
        k2e k2eVar = new k2e();
        k2eVar.bot = mk7.w1(i).s1(j);
        k2eVar.id = str;
        ConnectionsManager.getInstance(i).sendRequest(k2eVar, new rt0(i, zeVar, context, j, uleVar, sv0Var, pVar));
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.R1, 0, true, new d(this, (byte) 17), this.K0);
        this.T1 = f8fVar;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(2131752924, null);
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
            int u0 = yle.u0(yle.U6, this.K0);
            if (u0 != this.Y1) {
                this.Y1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ch9 ch9Var = this.m1;
        ch9Var.B0(Math.max((ch9Var.getAdapter() == null ? 0 : ch9Var.getAdapter().b()) - 1, 0));
    }
}
