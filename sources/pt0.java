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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pt0 extends nz0 {
    public final int R1;
    public final String S1;
    public jgf T1;
    public final mt0 U1;
    public boolean V1;
    public boolean W1;
    public final p X1;
    public int Y1;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    public pt0(Context context, int i, long j, fod fodVar, File file, xcd xcdVar, ave aveVar, dv0 dv0Var, p pVar) {
        super(context, (e) null, false, false, aveVar);
        ?? r11;
        int i2;
        ot0 U0;
        String str;
        String absolutePath;
        boolean z;
        char c;
        rsb rsbVar;
        TLRPC.TL_photo tL_photo;
        int i3;
        TLRPC.TL_photo tL_photo2;
        this.V1 = false;
        this.W1 = false;
        this.R1 = i;
        this.S1 = hif.r(rd7.w1(i).b2(Long.valueOf(j)));
        this.X1 = pVar;
        P0();
        this.B1 = pm.M(4.0f);
        this.C1 = pm.M(-10.0f);
        ghb ghbVar = fodVar.result;
        if (file != null && file.exists() && xcdVar == null) {
            str = ghbVar.type;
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
                    rsb rsbVar2 = new rsb();
                    rsbVar2.id = 0L;
                    rsbVar2.size = 0L;
                    rsbVar2.dc_id = 0;
                    rsbVar2.mime_type = ghbVar.content.mime_type;
                    rsbVar2.file_reference = new byte[0];
                    rsbVar2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                    jsb jsbVar = new jsb();
                    rsbVar2.attributes.add(jsbVar);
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
                            msb msbVar = new msb();
                            msbVar.alt = "";
                            msbVar.stickerset = new j5c();
                            rsbVar2.attributes.add(msbVar);
                            lsb lsbVar = new lsb();
                            int[] l1 = n57.l1(ghbVar);
                            lsbVar.w = l1[0];
                            lsbVar.h = l1[1];
                            rsbVar2.attributes.add(lsbVar);
                            jsbVar.file_name = "sticker.webp";
                            try {
                                if (ghbVar.thumb != null) {
                                    Bitmap H = uo5.H(new File(sc4.B(4), Utilities.a(ghbVar.thumb.url) + "." + uo5.x(ghbVar.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H != null) {
                                        qnc W = uo5.W(H, 90.0f, 90.0f, 55, false);
                                        if (W != null) {
                                            rsbVar2.thumbs.add(W);
                                            rsbVar2.flags |= 1;
                                        }
                                        H.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                xc4.g(th, true);
                                break;
                            }
                            break;
                        case 1:
                            jsbVar.file_name = "animation.gif";
                            if (!absolutePath.endsWith("mp4")) {
                                rsbVar2.mime_type = "image/gif";
                                break;
                            } else {
                                rsbVar2.mime_type = "video/mp4";
                                rsbVar2.attributes.add(new fsb());
                                break;
                            }
                        case 2:
                            int lastIndexOf = ghbVar.content.mime_type.lastIndexOf(47);
                            if (lastIndexOf == -1) {
                                jsbVar.file_name = "file";
                                break;
                            } else {
                                jsbVar.file_name = "file.".concat(ghbVar.content.mime_type.substring(lastIndexOf + 1));
                                break;
                            }
                        case 3:
                            gsb gsbVar = new gsb();
                            gsbVar.duration = n57.k1(ghbVar);
                            gsbVar.title = ghbVar.title;
                            int i4 = gsbVar.flags;
                            gsbVar.flags = i4 | 1;
                            String str2 = ghbVar.description;
                            if (str2 != null) {
                                gsbVar.performer = str2;
                                gsbVar.flags = i4 | 3;
                            }
                            jsbVar.file_name = "audio.mp3";
                            rsbVar2.attributes.add(gsbVar);
                            break;
                        case 4:
                            jsbVar.file_name = "video.mp4";
                            psb psbVar = new psb();
                            int[] l12 = n57.l1(ghbVar);
                            psbVar.w = l12[0];
                            psbVar.h = l12[1];
                            psbVar.duration = n57.k1(ghbVar);
                            psbVar.supports_streaming = true;
                            rsbVar2.attributes.add(psbVar);
                            try {
                                if (ghbVar.thumb != null) {
                                    Bitmap H2 = uo5.H(new File(sc4.B(4), Utilities.a(ghbVar.thumb.url) + "." + uo5.x(ghbVar.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H2 != null) {
                                        qnc W2 = uo5.W(H2, 90.0f, 90.0f, 55, false);
                                        if (W2 != null) {
                                            rsbVar2.thumbs.add(W2);
                                            rsbVar2.flags |= 1;
                                        }
                                        H2.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th2) {
                                xc4.g(th2, true);
                                break;
                            }
                            break;
                        case 5:
                            gsb gsbVar2 = new gsb();
                            gsbVar2.duration = n57.k1(ghbVar);
                            gsbVar2.voice = true;
                            jsbVar.file_name = "audio.ogg";
                            rsbVar2.attributes.add(gsbVar2);
                            break;
                    }
                    if (jsbVar.file_name == null) {
                        jsbVar.file_name = "file";
                    }
                    if (rsbVar2.mime_type == null) {
                        rsbVar2.mime_type = "application/octet-stream";
                    }
                    if (rsbVar2.thumbs.isEmpty()) {
                        unc uncVar = new unc();
                        int[] l13 = n57.l1(ghbVar);
                        uncVar.w = l13[0];
                        z = true;
                        uncVar.h = l13[1];
                        uncVar.size = 0;
                        uncVar.location = new TLRPC.TL_fileLocationUnavailable();
                        uncVar.type = "x";
                        rsbVar2.thumbs.add(uncVar);
                        rsbVar2.flags |= 1;
                    } else {
                        z = true;
                    }
                    rsbVar = rsbVar2;
                    tL_photo = null;
                    break;
                case "photo":
                    if (file.exists()) {
                        i3 = 0;
                        tL_photo2 = u6a.B(i).z(absolutePath, null, false);
                    } else {
                        i3 = 0;
                        tL_photo2 = null;
                    }
                    if (tL_photo2 == null) {
                        tL_photo2 = new TLRPC.TL_photo();
                        tL_photo2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                        tL_photo2.file_reference = new byte[i3];
                        unc uncVar2 = new unc();
                        int[] l14 = n57.l1(ghbVar);
                        uncVar2.w = l14[i3];
                        uncVar2.h = l14[1];
                        uncVar2.size = 1;
                        uncVar2.location = new TLRPC.TL_fileLocationUnavailable();
                        uncVar2.type = "x";
                        tL_photo2.sizes.add(uncVar2);
                    }
                    tL_photo = tL_photo2;
                    rsbVar = null;
                    z = true;
                    break;
                default:
                    tL_photo = null;
                    rsbVar = null;
                    break;
            }
            i2 = i;
            r11 = z;
            U0 = U0(i2, j, ghbVar, tL_photo, rsbVar, null);
        } else {
            r11 = 1;
            i2 = i;
            U0 = U0(i2, j, ghbVar, null, null, xcdVar);
        }
        ot0 ot0Var = U0;
        pl1 pl1Var = new pl1(aveVar, context, false);
        pl1Var.setDelegate(new asi((byte) 14));
        pl1Var.setCustomText(md6.M0(2131752922, null));
        lt0 lt0Var = new lt0(context, i2, (byte) 0);
        lt0Var.setDelegate(new cj2((byte) 15));
        lt0Var.P3(ot0Var, null, false, false, false, false);
        LinearLayout j2 = s98.j(context, r11);
        j2.addView(pl1Var, f2i.o(-1, -2));
        j2.addView(lt0Var, f2i.o(-1, -2));
        mt0 mt0Var = new mt0(context, null, (byte) 0);
        this.U1 = mt0Var;
        mt0Var.O(ro8.d(null, i2, j, eve.I.o()));
        mt0Var.addView(j2, f2i.d(-1, -1.0f, jq7.D1, 4.0f, 8.0f, 4.0f, 8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        e61 g = dja.g(24, aveVar, context, r11);
        g.i(md6.M0(2131752921, null), false, r11);
        g.setOnClickListener(new jt0(this, fodVar, pVar, i2, j, dv0Var));
        frameLayout.addView(g, f2i.d(-1, 48.0f, jq7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.addView(frameLayout, f2i.f(-2.0f, -1, 87, i5, 0, i5, 0));
        a89 a89Var = this.m1;
        int i6 = this.v0;
        a89Var.setPadding(i6, 0, i6, pm.M(68.0f) + r11);
        this.m1.z1();
        int i7 = eve.U6;
        p0(eve.u0(i7, this.K0));
        G(i7);
        this.T1.O(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [org.telegram.tgnet.TLRPC$Photo] */
    /* JADX WARN: Type inference failed for: r9v0, types: [rsb] */
    /* JADX WARN: Type inference failed for: r9v1, types: [dsb] */
    /* JADX WARN: Type inference failed for: r9v2, types: [dsb] */
    public static ot0 U0(int i, long j, ghb ghbVar, TLRPC.TL_photo tL_photo, rsb rsbVar, xcd xcdVar) {
        rqc rqcVar;
        TLRPC.TL_photo tL_photo2 = tL_photo;
        if (tL_photo == null) {
            tL_photo2 = ghbVar.photo;
        }
        if (rsbVar == 0) {
            rsbVar = ghbVar.document;
        }
        lgc lgcVar = new lgc();
        lgcVar.out = false;
        lgcVar.flags |= 2048;
        lgcVar.via_bot_id = j;
        lgcVar.date = ConnectionsManager.getInstance(i).getCurrentTime();
        lgcVar.peer_id = rd7.w1(i).C1(yhf.h(i).e());
        lgcVar.from_id = rd7.w1(i).C1(yhf.h(i).e());
        sgb sgbVar = ghbVar.send_message;
        if (sgbVar != null) {
            if (sgbVar instanceof ehb) {
                ehb ehbVar = (ehb) sgbVar;
                lgcVar.message = ehbVar.message;
                lgcVar.entities = ehbVar.entities;
            } else if (sgbVar instanceof vgb) {
                vgb vgbVar = (vgb) sgbVar;
                gec gecVar = new gec();
                gecVar.phone_number = vgbVar.phone_number;
                gecVar.first_name = vgbVar.first_name;
                gecVar.last_name = vgbVar.last_name;
                gecVar.vcard = vgbVar.vcard;
                lgcVar.flags |= 512;
                lgcVar.media = gecVar;
            } else if (sgbVar instanceof xgb) {
                pec pecVar = new pec();
                pecVar.geo = ((xgb) sgbVar).geo;
                lgcVar.flags |= 512;
                lgcVar.media = pecVar;
            } else if (sgbVar instanceof ahb) {
                ahb ahbVar = (ahb) sgbVar;
                gfc gfcVar = new gfc();
                gfcVar.geo = ahbVar.geo;
                gfcVar.title = ahbVar.title;
                gfcVar.address = ahbVar.address;
                gfcVar.venue_id = ahbVar.venue_id;
                gfcVar.provider = ahbVar.venue_type;
                lgcVar.flags |= 512;
                lgcVar.media = gfcVar;
            } else if (sgbVar instanceof tgb) {
                tgb tgbVar = (tgb) sgbVar;
                lgcVar.message = tgbVar.message;
                if (TLObject.hasFlag(tgbVar.flags, 2)) {
                    lgcVar.flags |= 128;
                    lgcVar.entities = tgbVar.entities;
                }
            } else if (sgbVar instanceof zgb) {
                zgb zgbVar = (zgb) sgbVar;
                wec wecVar = new wec();
                wecVar.shipping_address_requested = zgbVar.shipping_address_requested;
                wecVar.test = zgbVar.test;
                wecVar.title = zgbVar.title;
                wecVar.description = zgbVar.description;
                if (TLObject.hasFlag(zgbVar.flags, 1)) {
                    wecVar.flags |= 128;
                    wecVar.webPhoto = zgbVar.photo;
                }
                wecVar.currency = zgbVar.currency;
                wecVar.total_amount = zgbVar.total_amount;
                lgcVar.flags |= 512;
                lgcVar.media = wecVar;
            } else if (sgbVar instanceof chb) {
                chb chbVar = (chb) sgbVar;
                ifc ifcVar = new ifc();
                ifcVar.force_large_media = chbVar.force_large_media;
                ifcVar.force_small_media = chbVar.force_small_media;
                ifcVar.manual = chbVar.manual;
                ifcVar.safe = chbVar.safe;
                lgcVar.invert_media = chbVar.invert_media;
                lgcVar.message = chbVar.message;
                if (xcdVar != null) {
                    ifcVar.webpage = xcdVar;
                } else {
                    hdd hddVar = new hdd();
                    if (TLObject.hasFlag(chbVar.flags, 2)) {
                        lgcVar.flags |= 128;
                        lgcVar.entities = chbVar.entities;
                    }
                    String str = chbVar.url;
                    hddVar.display_url = str;
                    hddVar.url = str;
                    ifcVar.webpage = hddVar;
                }
                lgcVar.flags |= 512;
                lgcVar.media = ifcVar;
            } else if (sgbVar instanceof dhb) {
                lgcVar.flags2 |= TLObject.FLAG_13;
                lgcVar.rich_message = ((dhb) sgbVar).rich_message;
            } else if (sgbVar instanceof fhb) {
                fhb fhbVar = (fhb) sgbVar;
                kfc kfcVar = new kfc();
                kfcVar.width = fhbVar.width;
                kfcVar.height = fhbVar.height;
                kfcVar.payload = fhbVar.payload;
                kfcVar.public_data = fhbVar.public_data;
                kfcVar.public_data_hash = fhbVar.public_data_hash;
                kfcVar.chat_data = fhbVar.chat_data;
                kfcVar.widget_id = fhbVar.widget_id;
                lgcVar.message = fhbVar.message;
                lgcVar.entities = fhbVar.entities;
                lgcVar.invert_media = fhbVar.invert_media;
                lgcVar.flags |= 512;
                lgcVar.media = kfcVar;
            }
        }
        boolean z = ghbVar.send_message instanceof fhb;
        if (tL_photo2 != null) {
            zec zecVar = new zec();
            zecVar.photo = tL_photo2;
            lgcVar.flags |= 512;
            lgcVar.media = zecVar;
        } else if (rsbVar != 0) {
            kec kecVar = new kec();
            kecVar.flags |= 1;
            kecVar.voice = "voice".equalsIgnoreCase(ghbVar.type);
            kecVar.round = "round".equalsIgnoreCase(ghbVar.type);
            kecVar.document = rsbVar;
            lgcVar.flags |= 512;
            lgcVar.media = kecVar;
        }
        sgb sgbVar2 = ghbVar.send_message;
        if (sgbVar2 != null && (rqcVar = sgbVar2.reply_markup) != null) {
            lgcVar.flags |= 64;
            lgcVar.reply_markup = rqcVar;
        }
        return new ot0(i, lgcVar, z, ghbVar);
    }

    public static void V0(Context context, int i, long j, String str, ave aveVar, dv0 dv0Var, p pVar) {
        bf bfVar = new bf(3, null, context);
        bfVar.r(500L);
        qbe qbeVar = new qbe();
        qbeVar.bot = rd7.w1(i).s1(j);
        qbeVar.id = str;
        ConnectionsManager.getInstance(i).sendRequest(qbeVar, new dt0(i, bfVar, context, j, aveVar, dv0Var, pVar));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.R1, 0, true, new d(this, (byte) 17), this.K0);
        this.T1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131752924, null);
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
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

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            int u0 = eve.u0(eve.U6, this.K0);
            if (u0 != this.Y1) {
                this.Y1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a89 a89Var = this.m1;
        a89Var.B0(Math.max((a89Var.getAdapter() == null ? 0 : a89Var.getAdapter().b()) - 1, 0));
    }
}
