// default package

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioDecoder;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw3 implements vxa, ud, be9, o7, vkc, td6, o68, ac3, WriteToSocketDelegate, m8, je9, OnTokenCanceledListener, wj0, ni9, oe9, OnSuccessListener, ty7, v35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        ((j15) this.b).m1.j(kbdVar);
        return kbd.b;
    }

    @Override // ac3
    public final void a(bc3 bc3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) bc3Var);
    }

    @Override // o68
    public final void b(q68 q68Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        uma.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.d0();
        if (am.R1()) {
            externalActionActivity.d.d0();
        }
        ru7.e().k(ru7.q0, q68Var);
    }

    @Override // wj0
    public final long c(long j) {
        return nkc.j((j * r8.e) / 1000000, 0L, ((nn4) this.b).j - 1);
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        kx4 kx4Var = (kx4) this.b;
        ArrayList arrayList = kx4Var.c0;
        ArrayList arrayList2 = kx4Var.k0;
        if (i < 2 || kx4Var.a0 == null || !(view instanceof gx4)) {
            return false;
        }
        int i2 = i - 2;
        if (kx4Var.d0) {
            if (i2 == 0) {
                return false;
            }
            i2 = i - 3;
        } else if (kx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return false;
            }
            i2 -= arrayList.size();
        }
        if (i2 < 0 || i2 >= kx4Var.g0.size()) {
            return false;
        }
        vt6 vt6Var = (vt6) kx4Var.g0.get(i2);
        if (!arrayList2.isEmpty() || kx4Var.R) {
            return false;
        }
        if (arrayList2.contains(vt6Var)) {
            arrayList2.remove(vt6Var);
        } else {
            if (arrayList2.size() + 1 > kx4Var.S) {
                int i3 = -kx4Var.O;
                kx4Var.O = i3;
                am.D3(i3, view, null);
                gy0.E.a();
                return true;
            }
            arrayList2.add(vt6Var);
        }
        am.Y3(kx4Var.d);
        kx4Var.k();
        return true;
    }

    @Override // be9
    public final void e() {
        ((py3) this.b).invalidate();
    }

    @Override // v35
    public final int f() {
        return jwb.w0(jwb.a7, ((d25) this.b).H0);
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        sh4 sh4Var = (sh4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && sh4Var.y.isShowing()) {
            sh4Var.y.d(true);
        }
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        TLRPC.StickerSet stickerSet;
        float f;
        TLRPC.StickerSet stickerSet2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                y34 y34Var = (y34) obj3;
                ggc ggcVar = (ggc) obj;
                View view = (View) obj2;
                t34 t34Var = y34Var.c;
                y44 y44Var = y34Var.G;
                on0 on0Var = y44Var.b;
                Object obj4 = ggcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    r34 r34Var = (r34) ggcVar.I;
                    long j = y34Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        y34Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        y34Var.d = j2;
                        y34Var.f = r34Var.d;
                        y34Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = y34Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            y34Var.d = 0L;
                        } else {
                            y34Var.d = j4;
                            y34Var.f = tL_messages_stickerSet.documents;
                            y34Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = t34Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    is4 is4Var = (is4) t34Var.getChildAt(i);
                    if (is4Var != view) {
                        is4Var.a(false, true);
                    }
                }
                if (y34Var.d != 0 && y34Var.f.size() < y34Var.e.count) {
                    rx6 d0 = rx6.d0(y44Var.d1);
                    TLRPC.StickerSet stickerSet5 = y34Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        y34Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) ggcVar.H;
                hs4 hs4Var = y44Var.M;
                ArrayList arrayList = y34Var.f;
                y44Var.J(hs4Var, tLObject, stickerSet, (arrayList == null || arrayList.isEmpty()) ? null : (TLRPC.Document) y34Var.f.get(0), true, on0Var.e > 0.0f);
                ((is4) view).a(y34Var.d != 0, true);
                on0Var.a(y34Var.d != 0, true);
                y34Var.f();
                y44Var.W.a();
                if (y34Var.d != 0) {
                    t34Var.S1(view);
                    break;
                }
                break;
            case 6:
            default:
                r54 r54Var = (r54) obj3;
                View view2 = (View) obj2;
                if (((ggc) obj).d == 1 && r54Var.b != null) {
                    boolean z = !r54Var.c;
                    r54Var.c = z;
                    zp0 zp0Var = r54Var.h;
                    if (zp0Var != null) {
                        zp0Var.a(Boolean.valueOf(z), Boolean.valueOf(r54Var.d), Boolean.valueOf(r54Var.e));
                    }
                    ((ftb) view2).setChecked(r54Var.c);
                    r54Var.f.h3.O(true);
                    break;
                }
                break;
            case 7:
                t44 t44Var = (t44) obj3;
                ggc ggcVar2 = (ggc) obj;
                View view3 = (View) obj2;
                t34 t34Var2 = t44Var.c;
                y44 y44Var2 = t44Var.R;
                on0 on0Var2 = y44Var2.a;
                Object obj5 = ggcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    r34 r34Var2 = (r34) ggcVar2.I;
                    long j5 = t44Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        t44Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        t44Var.d = j6;
                        t44Var.f = r34Var2.d;
                        t44Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = t44Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            t44Var.d = 0L;
                        } else {
                            t44Var.d = j8;
                            t44Var.f = tL_messages_stickerSet2.documents;
                            t44Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = t34Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    is4 is4Var2 = (is4) t34Var2.getChildAt(i2);
                    if (is4Var2 != view3) {
                        is4Var2.a(false, true);
                    }
                }
                if (t44Var.d != 0 && t44Var.f.size() < t44Var.e.count) {
                    rx6 d02 = rx6.d0(y44Var2.d1);
                    TLRPC.StickerSet stickerSet7 = t44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        t44Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) ggcVar2.H;
                hs4 hs4Var2 = y44Var2.O;
                ArrayList arrayList2 = t44Var.f;
                y44Var2.J(hs4Var2, tLObject2, stickerSet2, (arrayList2 == null || arrayList2.isEmpty()) ? null : (TLRPC.Document) t44Var.f.get(0), false, on0Var2.e > f);
                ((is4) view3).a(t44Var.d != 0, true);
                on0Var2.a(t44Var.d != 0, true);
                t44Var.f();
                y44Var2.H0.a();
                if (t44Var.d != 0) {
                    t34Var2.S1(view3);
                    break;
                }
                break;
        }
    }

    @Override // td6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                ((sn8) obj).B((uy6) obj2);
                break;
            case 10:
                ((sn8) obj).l((x00) obj2);
                break;
            case 11:
                ((sn8) obj).m((iac) obj2);
                break;
            case 12:
                ((sn8) obj).x((u63) obj2);
                break;
            case 13:
                ((sn8) obj).B(((v84) obj2).a.Q);
                break;
            case 14:
                ((sn8) obj).L((kl7) obj2);
                break;
            default:
                ((sn8) obj).G((dh9) obj2);
                break;
        }
    }

    @Override // o7
    public final void j(int i) {
        ArrayList arrayList;
        String str;
        w04 w04Var = (w04) this.b;
        Pattern pattern = w04.L1;
        e eVar = w04Var.i1;
        i04 i04Var = w04Var.k1;
        if (i04Var == null || (arrayList = i04Var.b) == null || arrayList.isEmpty()) {
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) i04Var.b.get(0);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            str = "https://" + li7.s1(w04Var.a).P2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
        } else {
            str = "https://" + li7.s1(w04Var.a).P2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
        }
        String str2 = str;
        if (i != 1) {
            if (i == 2) {
                try {
                    am.g(str2);
                    new m41((FrameLayout) w04Var.b, w04Var.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
            return;
        }
        Context parentActivity = eVar != null ? eVar.getParentActivity() : null;
        if (parentActivity == null) {
            parentActivity = w04Var.getContext();
        }
        l04 l04Var = new l04(w04Var, parentActivity, str2, str2, w04Var.H0);
        if (eVar != null) {
            eVar.showDialog(l04Var);
        } else {
            l04Var.show();
        }
    }

    @Override // vxa
    public final void k(qxa qxaVar, float f, float f2) {
        ((mw3) this.b).i(qxaVar, f, f2);
    }

    @Override // com.google.android.gms.tasks.OnTokenCanceledListener
    public final void onCanceled() {
        Runnable runnable = ((Runnable[]) this.b)[0];
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((s33) this.b).invoke(obj);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((sw3) obj).a.d.p();
                break;
            case 6:
                rx6 d0 = rx6.d0(((q44) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new nu6(d0, (byte) 2));
                break;
            default:
                ((pk7) obj).run();
                break;
        }
    }

    @Override // ni9
    public final void q(long j, o58 o58Var) {
        m4e.a(j, o58Var, ((pu4) this.b).K);
    }

    @Override // org.telegram.tgnet.WriteToSocketDelegate
    public final void run() {
        Utilities.d.b(new tg4((xg4) this.b, (byte) 3));
    }

    @Override // je9
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
