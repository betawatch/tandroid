// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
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
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks3 implements st7, msa, fe, w89, m7, pfc, z96, m18, jp5, bb3, WriteToSocketDelegate, k8, f99, OnTokenCanceledListener, mj0, ld9, k99, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ks3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        ls3 ls3Var = (ls3) this.b;
        ls3Var.e = t5dVar;
        gs5 H0 = hm.H0(t5dVar, false);
        gs5 H02 = hm.H0(t5dVar, true);
        if (!ls3Var.f.equals(H0) || !ls3Var.h.equals(H02)) {
            hm.m = H0.b;
            hm.n = H0.d;
            ls3Var.f = H0;
            ls3Var.h = H02;
            ls3Var.requestLayout();
        }
        int childCount = ls3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ls3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                lkc.b(childAt, t5dVar);
            }
        }
        ls3Var.invalidate();
        return t5d.b;
    }

    @Override // bb3
    public final void a(cb3 cb3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) cb3Var);
    }

    @Override // m18
    public final void b(o18 o18Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        rha.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (hm.O1()) {
            externalActionActivity.d.e0();
        }
        op7.e().k(op7.o0, o18Var);
    }

    @Override // mj0
    public final long c(long j) {
        return ifc.j((j * r8.e) / 1000000, 0L, ((kl4) this.b).j - 1);
    }

    @Override // k99
    public final boolean d(int i, View view) {
        cv4 cv4Var = (cv4) this.b;
        ArrayList arrayList = cv4Var.c0;
        ArrayList arrayList2 = cv4Var.k0;
        if (i < 2 || cv4Var.a0 == null || !(view instanceof yu4)) {
            return false;
        }
        int i2 = i - 2;
        if (cv4Var.d0) {
            if (i2 == 0) {
                return false;
            }
            i2 = i - 3;
        } else if (cv4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return false;
            }
            i2 -= arrayList.size();
        }
        if (i2 < 0 || i2 >= cv4Var.g0.size()) {
            return false;
        }
        lq6 lq6Var = (lq6) cv4Var.g0.get(i2);
        if (!arrayList2.isEmpty() || cv4Var.R) {
            return false;
        }
        if (arrayList2.contains(lq6Var)) {
            arrayList2.remove(lq6Var);
        } else {
            if (arrayList2.size() + 1 > cv4Var.S) {
                int i3 = -cv4Var.O;
                cv4Var.O = i3;
                hm.A3(i3, view, null);
                xx0.E.a();
                return true;
            }
            arrayList2.add(lq6Var);
        }
        hm.V3(cv4Var.d);
        cv4Var.k();
        return true;
    }

    @Override // w89
    public final void f() {
        ((jx3) this.b).invalidate();
    }

    @Override // msa
    public final void h(isa isaVar, float f, float f2) {
        ((kv3) this.b).i(isaVar, f, f2);
    }

    @Override // z96
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ((mi8) obj).B((lv6) obj2);
                break;
            case 11:
                ((mi8) obj).l((o00) obj2);
                break;
            case 12:
                ((mi8) obj).m((d5c) obj2);
                break;
            case 13:
                ((mi8) obj).x((u53) obj2);
                break;
            case 14:
                ((mi8) obj).B(((q74) obj2).a.Q);
                break;
            case 15:
                ((mi8) obj).L((yh7) obj2);
                break;
            default:
                ((mi8) obj).G((bc9) obj2);
                break;
        }
    }

    @Override // m7
    public final void j(int i) {
        ArrayList arrayList;
        String str;
        qz3 qz3Var = (qz3) this.b;
        Pattern pattern = qz3.P1;
        e eVar = qz3Var.m1;
        cz3 cz3Var = qz3Var.o1;
        if (cz3Var == null || (arrayList = cz3Var.b) == null || arrayList.isEmpty()) {
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) cz3Var.b.get(0);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            str = "https://" + ye7.t1(qz3Var.a).N2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
        } else {
            str = "https://" + ye7.t1(qz3Var.a).N2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
        }
        String str2 = str;
        if (i != 1) {
            if (i == 2) {
                try {
                    hm.g(str2);
                    new d41((FrameLayout) qz3Var.b, qz3Var.J0).k(false).j();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            }
            return;
        }
        Context parentActivity = eVar != null ? eVar.getParentActivity() : null;
        if (parentActivity == null) {
            parentActivity = qz3Var.getContext();
        }
        fz3 fz3Var = new fz3(qz3Var, parentActivity, str2, str2, qz3Var.J0);
        if (eVar != null) {
            eVar.showDialog(fz3Var);
        } else {
            fz3Var.show();
        }
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        TLRPC.StickerSet stickerSet;
        float f;
        TLRPC.StickerSet stickerSet2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                t24 t24Var = (t24) obj3;
                ebc ebcVar = (ebc) obj;
                View view = (View) obj2;
                o24 o24Var = t24Var.c;
                t34 t34Var = t24Var.G;
                fn0 fn0Var = t34Var.b;
                Object obj4 = ebcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    m24 m24Var = (m24) ebcVar.I;
                    long j = t24Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        t24Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        t24Var.d = j2;
                        t24Var.f = m24Var.d;
                        t24Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = t24Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            t24Var.d = 0L;
                        } else {
                            t24Var.d = j4;
                            t24Var.f = tL_messages_stickerSet.documents;
                            t24Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = o24Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    dq4 dq4Var = (dq4) o24Var.getChildAt(i);
                    if (dq4Var != view) {
                        dq4Var.a(false, true);
                    }
                }
                if (t24Var.d != 0 && t24Var.f.size() < t24Var.e.count) {
                    iu6 d0 = iu6.d0(t34Var.d1);
                    TLRPC.StickerSet stickerSet5 = t24Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        t24Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) ebcVar.H;
                cq4 cq4Var = t34Var.M;
                ArrayList arrayList = t24Var.f;
                t34Var.I(cq4Var, tLObject, stickerSet, (arrayList == null || arrayList.isEmpty()) ? null : (TLRPC.Document) t24Var.f.get(0), true, fn0Var.e > 0.0f);
                ((dq4) view).a(t24Var.d != 0, true);
                fn0Var.a(t24Var.d != 0, true);
                t24Var.f();
                t34Var.W.a();
                if (t24Var.d != 0) {
                    o24Var.N1(view);
                    break;
                }
                break;
            case 7:
            default:
                m44 m44Var = (m44) obj3;
                View view2 = (View) obj2;
                if (((ebc) obj).d == 1 && m44Var.b != null) {
                    boolean z = !m44Var.c;
                    m44Var.c = z;
                    qp0 qp0Var = m44Var.h;
                    if (qp0Var != null) {
                        qp0Var.a(Boolean.valueOf(z), Boolean.valueOf(m44Var.d), Boolean.valueOf(m44Var.e));
                    }
                    ((xnb) view2).setChecked(m44Var.c);
                    m44Var.f.g3.O(true);
                    break;
                }
                break;
            case 8:
                o34 o34Var = (o34) obj3;
                ebc ebcVar2 = (ebc) obj;
                View view3 = (View) obj2;
                o24 o24Var2 = o34Var.c;
                t34 t34Var2 = o34Var.R;
                fn0 fn0Var2 = t34Var2.a;
                Object obj5 = ebcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    m24 m24Var2 = (m24) ebcVar2.I;
                    long j5 = o34Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        o34Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        o34Var.d = j6;
                        o34Var.f = m24Var2.d;
                        o34Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = o34Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            o34Var.d = 0L;
                        } else {
                            o34Var.d = j8;
                            o34Var.f = tL_messages_stickerSet2.documents;
                            o34Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = o24Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    dq4 dq4Var2 = (dq4) o24Var2.getChildAt(i2);
                    if (dq4Var2 != view3) {
                        dq4Var2.a(false, true);
                    }
                }
                if (o34Var.d != 0 && o34Var.f.size() < o34Var.e.count) {
                    iu6 d02 = iu6.d0(t34Var2.d1);
                    TLRPC.StickerSet stickerSet7 = o34Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        o34Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) ebcVar2.H;
                cq4 cq4Var2 = t34Var2.O;
                ArrayList arrayList2 = o34Var.f;
                t34Var2.I(cq4Var2, tLObject2, stickerSet2, (arrayList2 == null || arrayList2.isEmpty()) ? null : (TLRPC.Document) o34Var.f.get(0), false, fn0Var2.e > f);
                ((dq4) view3).a(o34Var.d != 0, true);
                fn0Var2.a(o34Var.d != 0, true);
                o34Var.f();
                t34Var2.H0.a();
                if (o34Var.d != 0) {
                    o24Var2.N1(view3);
                    break;
                }
                break;
        }
    }

    @Override // ld9
    public final void o(long j, n08 n08Var) {
        tyd.a(j, n08Var, ((js4) this.b).K);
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
        ((s23) this.b).invoke(obj);
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        lf4 lf4Var = (lf4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && lf4Var.y.isShowing()) {
            lf4Var.y.d(true);
        }
    }

    @Override // org.telegram.tgnet.WriteToSocketDelegate
    public final void run() {
        Utilities.d.c(new me4((qe4) this.b, (byte) 3));
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((ov3) obj).a.d.p();
                break;
            case 7:
                iu6 d0 = iu6.d0(((l34) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new dr6(d0, (byte) 2));
                break;
            default:
                ((eh7) obj).run();
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ya4 ya4Var = (ya4) this.b;
        if (!z || z2 || ya4Var.R < 1.0f) {
            return;
        }
        ya4Var.post(new zw3((Object) ya4Var, (byte) 15));
    }

    @Override // f99
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }
}
