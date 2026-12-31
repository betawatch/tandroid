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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class st0 extends sz0 {
    public final int R1;
    public final String S1;
    public kgf T1;
    public final pt0 U1;
    public boolean V1;
    public boolean W1;
    public final p X1;
    public int Y1;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    public st0(Context context, int i, long j, aod aodVar, File file, tcd tcdVar, wue wueVar, hv0 hv0Var, p pVar) {
        super(context, (e) null, false, false, wueVar);
        ?? r11;
        int i2;
        rt0 U0;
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
        this.S1 = iif.r(gg7.w1(i).b2(Long.valueOf(j)));
        this.X1 = pVar;
        P0();
        this.B1 = pm.M(4.0f);
        this.C1 = pm.M(-10.0f);
        pmb pmbVar = aodVar.result;
        if (file != null && file.exists() && tcdVar == null) {
            str = pmbVar.type;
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
                    tL_document2.mime_type = pmbVar.content.mime_type;
                    tL_document2.file_reference = new byte[0];
                    tL_document2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                    mvb mvbVar = new mvb();
                    tL_document2.attributes.add(mvbVar);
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
                            pvb pvbVar = new pvb();
                            pvbVar.alt = "";
                            pvbVar.stickerset = new z6c();
                            tL_document2.attributes.add(pvbVar);
                            ovb ovbVar = new ovb();
                            int[] l1 = z77.l1(pmbVar);
                            ovbVar.w = l1[0];
                            ovbVar.h = l1[1];
                            tL_document2.attributes.add(ovbVar);
                            mvbVar.file_name = "sticker.webp";
                            try {
                                if (pmbVar.thumb != null) {
                                    Bitmap H = sq5.H(new File(le4.B(4), Utilities.a(pmbVar.thumb.url) + "." + sq5.x(pmbVar.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H != null) {
                                        TLRPC.PhotoSize V = sq5.V(H, 90.0f, 90.0f, 55, false);
                                        if (V != null) {
                                            tL_document2.thumbs.add(V);
                                            tL_document2.flags |= 1;
                                        }
                                        H.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                qe4.g(th, true);
                                break;
                            }
                            break;
                        case 1:
                            mvbVar.file_name = "animation.gif";
                            if (!absolutePath.endsWith("mp4")) {
                                tL_document2.mime_type = "image/gif";
                                break;
                            } else {
                                tL_document2.mime_type = "video/mp4";
                                tL_document2.attributes.add(new kvb());
                                break;
                            }
                        case 2:
                            int lastIndexOf = pmbVar.content.mime_type.lastIndexOf(47);
                            if (lastIndexOf == -1) {
                                mvbVar.file_name = "file";
                                break;
                            } else {
                                mvbVar.file_name = "file.".concat(pmbVar.content.mime_type.substring(lastIndexOf + 1));
                                break;
                            }
                        case 3:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio.duration = z77.k1(pmbVar);
                            tL_documentAttributeAudio.title = pmbVar.title;
                            int i4 = tL_documentAttributeAudio.flags;
                            tL_documentAttributeAudio.flags = i4 | 1;
                            String str2 = pmbVar.description;
                            if (str2 != null) {
                                tL_documentAttributeAudio.performer = str2;
                                tL_documentAttributeAudio.flags = i4 | 3;
                            }
                            mvbVar.file_name = "audio.mp3";
                            tL_document2.attributes.add(tL_documentAttributeAudio);
                            break;
                        case 4:
                            mvbVar.file_name = "video.mp4";
                            qvb qvbVar = new qvb();
                            int[] l12 = z77.l1(pmbVar);
                            qvbVar.w = l12[0];
                            qvbVar.h = l12[1];
                            qvbVar.duration = z77.k1(pmbVar);
                            qvbVar.supports_streaming = true;
                            tL_document2.attributes.add(qvbVar);
                            try {
                                if (pmbVar.thumb != null) {
                                    Bitmap H2 = sq5.H(new File(le4.B(4), Utilities.a(pmbVar.thumb.url) + "." + sq5.x(pmbVar.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H2 != null) {
                                        TLRPC.PhotoSize V2 = sq5.V(H2, 90.0f, 90.0f, 55, false);
                                        if (V2 != null) {
                                            tL_document2.thumbs.add(V2);
                                            tL_document2.flags |= 1;
                                        }
                                        H2.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th2) {
                                qe4.g(th2, true);
                                break;
                            }
                            break;
                        case 5:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio2.duration = z77.k1(pmbVar);
                            tL_documentAttributeAudio2.voice = true;
                            mvbVar.file_name = "audio.ogg";
                            tL_document2.attributes.add(tL_documentAttributeAudio2);
                            break;
                    }
                    if (mvbVar.file_name == null) {
                        mvbVar.file_name = "file";
                    }
                    if (tL_document2.mime_type == null) {
                        tL_document2.mime_type = "application/octet-stream";
                    }
                    if (tL_document2.thumbs.isEmpty()) {
                        TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                        int[] l13 = z77.l1(pmbVar);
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
                        tL_photo2 = hba.B(i).z(absolutePath, null, false);
                    } else {
                        i3 = 0;
                        tL_photo2 = null;
                    }
                    if (tL_photo2 == null) {
                        tL_photo2 = new TLRPC.TL_photo();
                        tL_photo2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                        tL_photo2.file_reference = new byte[i3];
                        TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                        int[] l14 = z77.l1(pmbVar);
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
            U0 = U0(i2, j, pmbVar, tL_photo, tL_document, null);
        } else {
            r11 = 1;
            i2 = i;
            U0 = U0(i2, j, pmbVar, null, null, tcdVar);
        }
        rt0 rt0Var = U0;
        wl1 wl1Var = new wl1(wueVar, context, false);
        wl1Var.setDelegate(new hsi((byte) 14));
        wl1Var.setCustomText(rf6.M0(2131752922, null));
        ot0 ot0Var = new ot0(context, i2, (byte) 0);
        ot0Var.setDelegate(new yj2((byte) 15));
        ot0Var.P3(rt0Var, null, false, false, false, false);
        LinearLayout j2 = dd8.j(context, r11);
        j2.addView(wl1Var, g2i.o(-1, -2));
        j2.addView(ot0Var, g2i.o(-1, -2));
        pt0 pt0Var = new pt0(context, null, (byte) 0);
        this.U1 = pt0Var;
        pt0Var.O(ur8.d(null, i2, j, ave.I.o()));
        pt0Var.addView(j2, g2i.d(-1, -1.0f, ws7.D1, 4.0f, 8.0f, 4.0f, 8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        k61 i5 = loa.i(24, wueVar, context, r11);
        i5.i(rf6.M0(2131752921, null), false, r11);
        i5.setOnClickListener(new mt0(this, aodVar, pVar, i2, j, hv0Var));
        frameLayout.addView(i5, g2i.d(-1, 48.0f, ws7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        ViewGroup viewGroup = this.b;
        int i6 = this.v0;
        viewGroup.addView(frameLayout, g2i.f(-2.0f, -1, 87, i6, 0, i6, 0));
        rb9 rb9Var = this.m1;
        int i7 = this.v0;
        rb9Var.setPadding(i7, 0, i7, pm.M(68.0f) + r11);
        this.m1.z1();
        int i8 = ave.U6;
        o0(ave.u0(i8, this.K0));
        F(i8);
        this.T1.O(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [org.telegram.tgnet.TLRPC$Photo] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.tgnet.TLRPC$TL_document] */
    /* JADX WARN: Type inference failed for: r9v1, types: [org.telegram.tgnet.TLRPC$Document] */
    /* JADX WARN: Type inference failed for: r9v2, types: [org.telegram.tgnet.TLRPC$Document] */
    public static rt0 U0(int i, long j, pmb pmbVar, TLRPC.TL_photo tL_photo, TLRPC.TL_document tL_document, tcd tcdVar) {
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.TL_photo tL_photo2 = tL_photo;
        if (tL_photo == null) {
            tL_photo2 = pmbVar.photo;
        }
        if (tL_document == 0) {
            tL_document = pmbVar.document;
        }
        thc thcVar = new thc();
        thcVar.out = false;
        thcVar.flags |= 2048;
        thcVar.via_bot_id = j;
        thcVar.date = ConnectionsManager.getInstance(i).getCurrentTime();
        thcVar.peer_id = gg7.w1(i).C1(zhf.h(i).e());
        thcVar.from_id = gg7.w1(i).C1(zhf.h(i).e());
        amb ambVar = pmbVar.send_message;
        if (ambVar != null) {
            if (ambVar instanceof nmb) {
                nmb nmbVar = (nmb) ambVar;
                thcVar.message = nmbVar.message;
                thcVar.entities = nmbVar.entities;
            } else if (ambVar instanceof dmb) {
                dmb dmbVar = (dmb) ambVar;
                nfc nfcVar = new nfc();
                nfcVar.phone_number = dmbVar.phone_number;
                nfcVar.first_name = dmbVar.first_name;
                nfcVar.last_name = dmbVar.last_name;
                nfcVar.vcard = dmbVar.vcard;
                thcVar.flags |= 512;
                thcVar.media = nfcVar;
            } else if (ambVar instanceof fmb) {
                xfc xfcVar = new xfc();
                xfcVar.geo = ((fmb) ambVar).geo;
                thcVar.flags |= 512;
                thcVar.media = xfcVar;
            } else if (ambVar instanceof jmb) {
                jmb jmbVar = (jmb) ambVar;
                mgc mgcVar = new mgc();
                mgcVar.geo = jmbVar.geo;
                mgcVar.title = jmbVar.title;
                mgcVar.address = jmbVar.address;
                mgcVar.venue_id = jmbVar.venue_id;
                mgcVar.provider = jmbVar.venue_type;
                thcVar.flags |= 512;
                thcVar.media = mgcVar;
            } else if (ambVar instanceof bmb) {
                bmb bmbVar = (bmb) ambVar;
                thcVar.message = bmbVar.message;
                if (TLObject.hasFlag(bmbVar.flags, 2)) {
                    thcVar.flags |= 128;
                    thcVar.entities = bmbVar.entities;
                }
            } else if (ambVar instanceof imb) {
                imb imbVar = (imb) ambVar;
                TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
                tL_messageMediaInvoice.shipping_address_requested = imbVar.shipping_address_requested;
                tL_messageMediaInvoice.test = imbVar.test;
                tL_messageMediaInvoice.title = imbVar.title;
                tL_messageMediaInvoice.description = imbVar.description;
                if (TLObject.hasFlag(imbVar.flags, 1)) {
                    tL_messageMediaInvoice.flags |= 128;
                    tL_messageMediaInvoice.webPhoto = imbVar.photo;
                }
                tL_messageMediaInvoice.currency = imbVar.currency;
                tL_messageMediaInvoice.total_amount = imbVar.total_amount;
                thcVar.flags |= 512;
                thcVar.media = tL_messageMediaInvoice;
            } else if (ambVar instanceof lmb) {
                lmb lmbVar = (lmb) ambVar;
                ogc ogcVar = new ogc();
                ogcVar.force_large_media = lmbVar.force_large_media;
                ogcVar.force_small_media = lmbVar.force_small_media;
                ogcVar.manual = lmbVar.manual;
                ogcVar.safe = lmbVar.safe;
                thcVar.invert_media = lmbVar.invert_media;
                thcVar.message = lmbVar.message;
                if (tcdVar != null) {
                    ogcVar.webpage = tcdVar;
                } else {
                    edd eddVar = new edd();
                    if (TLObject.hasFlag(lmbVar.flags, 2)) {
                        thcVar.flags |= 128;
                        thcVar.entities = lmbVar.entities;
                    }
                    String str = lmbVar.url;
                    eddVar.display_url = str;
                    eddVar.url = str;
                    ogcVar.webpage = eddVar;
                }
                thcVar.flags |= 512;
                thcVar.media = ogcVar;
            } else if (ambVar instanceof mmb) {
                thcVar.flags2 |= TLObject.FLAG_13;
                thcVar.rich_message = ((mmb) ambVar).rich_message;
            } else if (ambVar instanceof omb) {
                omb ombVar = (omb) ambVar;
                qgc qgcVar = new qgc();
                qgcVar.width = ombVar.width;
                qgcVar.height = ombVar.height;
                qgcVar.payload = ombVar.payload;
                qgcVar.public_data = ombVar.public_data;
                qgcVar.public_data_hash = ombVar.public_data_hash;
                qgcVar.chat_data = ombVar.chat_data;
                qgcVar.widget_id = ombVar.widget_id;
                thcVar.message = ombVar.message;
                thcVar.entities = ombVar.entities;
                thcVar.invert_media = ombVar.invert_media;
                thcVar.flags |= 512;
                thcVar.media = qgcVar;
            }
        }
        boolean z = pmbVar.send_message instanceof omb;
        if (tL_photo2 != null) {
            fgc fgcVar = new fgc();
            fgcVar.photo = tL_photo2;
            thcVar.flags |= 512;
            thcVar.media = fgcVar;
        } else if (tL_document != 0) {
            rfc rfcVar = new rfc();
            rfcVar.flags |= 1;
            rfcVar.voice = "voice".equalsIgnoreCase(pmbVar.type);
            rfcVar.round = "round".equalsIgnoreCase(pmbVar.type);
            rfcVar.document = tL_document;
            thcVar.flags |= 512;
            thcVar.media = rfcVar;
        }
        amb ambVar2 = pmbVar.send_message;
        if (ambVar2 != null && (replyMarkup = ambVar2.reply_markup) != null) {
            thcVar.flags |= 64;
            thcVar.reply_markup = replyMarkup;
        }
        return new rt0(i, thcVar, z, pmbVar);
    }

    public static void V0(Context context, int i, long j, String str, wue wueVar, hv0 hv0Var, p pVar) {
        bf bfVar = new bf(3, null, context);
        bfVar.r(500L);
        lbe lbeVar = new lbe();
        lbeVar.bot = gg7.w1(i).s1(j);
        lbeVar.id = str;
        ConnectionsManager.getInstance(i).sendRequest(lbeVar, new gt0(i, bfVar, context, j, wueVar, hv0Var, pVar));
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.R1, 0, true, new d(this, (byte) 17), this.K0);
        this.T1 = kgfVar;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return rf6.M0(2131752924, null);
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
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

    @Override // sy0
    public final void l0() {
        try {
            super.l0();
            int u0 = ave.u0(ave.U6, this.K0);
            if (u0 != this.Y1) {
                this.Y1 = u0;
                o0(u0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rb9 rb9Var = this.m1;
        rb9Var.B0(Math.max((rb9Var.getAdapter() == null ? 0 : rb9Var.getAdapter().b()) - 1, 0));
    }
}
