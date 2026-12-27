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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx3 implements v68, w7b, ve, tm9, o7, cge, zk6, te8, te3, WriteToSocketDelegate, m8, an9, OnTokenCanceledListener, el0, fr9, fn9, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tx3(iq2 iq2Var, m5e m5eVar) {
        this.a = (byte) 19;
        this.b = iq2Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        ux3 ux3Var = (ux3) this.b;
        ux3Var.e = h8fVar;
        r26 J0 = an.J0(h8fVar, false);
        r26 J02 = an.J0(h8fVar, true);
        if (!ux3Var.f.equals(J0) || !ux3Var.h.equals(J02)) {
            an.m = J0.b;
            an.n = J0.d;
            ux3Var.f = J0;
            ux3Var.h = J02;
            ux3Var.requestLayout();
        }
        int childCount = ux3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ux3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                dme.b(childAt, h8fVar);
            }
        }
        ux3Var.invalidate();
        return h8f.b;
    }

    @Override // te3
    public final void a(ue3 ue3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) ue3Var);
    }

    @Override // te8
    public final void b(ve8 ve8Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        pwa.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (an.S1()) {
            externalActionActivity.d.e0();
        }
        q28.e().k(q28.q0, ve8Var);
    }

    @Override // el0
    public final long c(long j) {
        return ufe.k((j * r8.e) / 1000000, 0L, ((us4) this.b).j - 1);
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        b35 b35Var = (b35) this.b;
        ArrayList arrayList = b35Var.f0;
        ArrayList arrayList2 = b35Var.n0;
        if (i < 2 || b35Var.d0 == null || !(view instanceof x25)) {
            return false;
        }
        int i2 = i - 2;
        if (b35Var.g0) {
            if (i2 == 0) {
                return false;
            }
            i2 = i - 3;
        } else if (b35Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return false;
            }
            i2 -= arrayList.size();
        }
        if (i2 < 0 || i2 >= b35Var.j0.size()) {
            return false;
        }
        f17 f17Var = (f17) b35Var.j0.get(i2);
        if (!arrayList2.isEmpty() || b35Var.U) {
            return false;
        }
        if (arrayList2.contains(f17Var)) {
            arrayList2.remove(f17Var);
        } else {
            if (arrayList2.size() + 1 > b35Var.V) {
                int i3 = -b35Var.R;
                b35Var.R = i3;
                an.F3(i3, view, null);
                oz0.H.a();
                return true;
            }
            arrayList2.add(f17Var);
        }
        an.a4(b35Var.d);
        b35Var.k();
        return true;
    }

    @Override // tm9
    public final void f() {
        ((b34) this.b).invalidate();
    }

    @Override // w7b
    public final void i(s7b s7bVar, float f, float f2) {
        ((r04) this.b).i(s7bVar, f, f2);
    }

    @Override // zk6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ((xv8) obj).C((f67) obj2);
                break;
            case 11:
                ((xv8) obj).l((c20) obj2);
                break;
            case 12:
                ((xv8) obj).n((r4e) obj2);
                break;
            case 13:
                ((xv8) obj).y((f93) obj2);
                break;
            case 14:
                ((xv8) obj).C(((md4) obj2).a.Q);
                break;
            case 15:
                ((xv8) obj).M((ys7) obj2);
                break;
            case 16:
                ((xv8) obj).H((up9) obj2);
                break;
            default:
                ((iq2) obj2).getClass();
                ((g4a) obj).getClass();
                break;
        }
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        TLRPC.StickerSet stickerSet;
        float f;
        TLRPC.StickerSet stickerSet2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                i84 i84Var = (i84) obj3;
                zae zaeVar = (zae) obj;
                View view = (View) obj2;
                d84 d84Var = i84Var.c;
                i94 i94Var = i84Var.J;
                bp0 bp0Var = i94Var.b;
                Object obj4 = zaeVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    b84 b84Var = (b84) zaeVar.I;
                    long j = i84Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        i84Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        i84Var.d = j2;
                        i84Var.f = b84Var.d;
                        i84Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = i84Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            i84Var.d = 0L;
                        } else {
                            i84Var.d = j4;
                            i84Var.f = tL_messages_stickerSet.documents;
                            i84Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = d84Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    rx4 rx4Var = (rx4) d84Var.getChildAt(i);
                    if (rx4Var != view) {
                        rx4Var.a(false, true);
                    }
                }
                if (i84Var.d != 0 && i84Var.f.size() < i84Var.e.count) {
                    c57 e0 = c57.e0(i94Var.g1);
                    TLRPC.StickerSet stickerSet5 = i84Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0(tL_inputStickerSetID, false);
                    if (o0 != null) {
                        i84Var.f = o0.documents;
                    }
                }
                TLObject tLObject = (TLObject) zaeVar.H;
                qx4 qx4Var = i94Var.P;
                ArrayList arrayList = i84Var.f;
                i94Var.H(qx4Var, tLObject, stickerSet, (arrayList == null || arrayList.isEmpty()) ? null : (TLRPC.Document) i84Var.f.get(0), true, bp0Var.e > 0.0f);
                ((rx4) view).a(i84Var.d != 0, true);
                bp0Var.a(i84Var.d != 0, true);
                i84Var.f();
                i94Var.c0.a();
                if (i84Var.d != 0) {
                    d84Var.U1(view);
                    break;
                }
                break;
            case 7:
            default:
                ba4 ba4Var = (ba4) obj3;
                View view2 = (View) obj2;
                if (((zae) obj).d == 1 && ba4Var.b != null) {
                    boolean z = !ba4Var.c;
                    ba4Var.c = z;
                    kr0 kr0Var = ba4Var.h;
                    if (kr0Var != null) {
                        kr0Var.a(Boolean.valueOf(z), Boolean.valueOf(ba4Var.d), Boolean.valueOf(ba4Var.e));
                    }
                    ((cnd) view2).setChecked(ba4Var.c);
                    ba4Var.f.j3.O(true);
                    break;
                }
                break;
            case 8:
                d94 d94Var = (d94) obj3;
                zae zaeVar2 = (zae) obj;
                View view3 = (View) obj2;
                d84 d84Var2 = d94Var.c;
                i94 i94Var2 = d94Var.U;
                bp0 bp0Var2 = i94Var2.a;
                Object obj5 = zaeVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    b84 b84Var2 = (b84) zaeVar2.I;
                    long j5 = d94Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        d94Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        d94Var.d = j6;
                        d94Var.f = b84Var2.d;
                        d94Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = d94Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            d94Var.d = 0L;
                        } else {
                            d94Var.d = j8;
                            d94Var.f = tL_messages_stickerSet2.documents;
                            d94Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = d84Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    rx4 rx4Var2 = (rx4) d84Var2.getChildAt(i2);
                    if (rx4Var2 != view3) {
                        rx4Var2.a(false, true);
                    }
                }
                if (d94Var.d != 0 && d94Var.f.size() < d94Var.e.count) {
                    c57 e02 = c57.e0(i94Var2.g1);
                    TLRPC.StickerSet stickerSet7 = d94Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet o02 = e02.o0(tL_inputStickerSetID2, false);
                    if (o02 != null) {
                        d94Var.f = o02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) zaeVar2.H;
                qx4 qx4Var2 = i94Var2.R;
                ArrayList arrayList2 = d94Var.f;
                i94Var2.H(qx4Var2, tLObject2, stickerSet2, (arrayList2 == null || arrayList2.isEmpty()) ? null : (TLRPC.Document) d94Var.f.get(0), false, bp0Var2.e > f);
                ((rx4) view3).a(d94Var.d != 0, true);
                bp0Var2.a(d94Var.d != 0, true);
                d94Var.f();
                i94Var2.K0.a();
                if (d94Var.d != 0) {
                    d84Var2.U1(view3);
                    break;
                }
                break;
        }
    }

    @Override // o7
    public final void l(int i) {
        ArrayList arrayList;
        String str;
        h54 h54Var = (h54) this.b;
        Pattern pattern = h54.O1;
        e eVar = h54Var.l1;
        u44 u44Var = h54Var.n1;
        if (u44Var == null || (arrayList = u44Var.b) == null || arrayList.isEmpty()) {
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u44Var.b.get(0);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            str = "https://" + wp7.w1(h54Var.a).S2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
        } else {
            str = "https://" + wp7.w1(h54Var.a).S2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
        }
        String str2 = str;
        if (i != 1) {
            if (i == 2) {
                try {
                    an.g(str2);
                    new w51((FrameLayout) h54Var.b, h54Var.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            }
            return;
        }
        Context parentActivity = eVar != null ? eVar.getParentActivity() : null;
        if (parentActivity == null) {
            parentActivity = h54Var.getContext();
        }
        x44 x44Var = new x44(h54Var, parentActivity, str2, str2, h54Var.K0);
        if (eVar != null) {
            eVar.showDialog(x44Var);
        } else {
            x44Var.show();
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        tm4 tm4Var = (tm4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && tm4Var.y.isShowing()) {
            tm4Var.y.d(true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((x04) obj).a.d.p();
                break;
            case 7:
                c57 e0 = c57.e0(((a94) obj).w.g1);
                e0.getConnectionsManager().sendRequest(new l2d(), new y17(e0, (byte) 2));
                break;
            default:
                ((bs7) obj).run();
                break;
        }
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
        ((d63) this.b).invoke(obj);
    }

    @Override // fr9
    public final void r(long j, td8 td8Var) {
        y1g.a(j, td8Var, ((g05) this.b).K);
    }

    @Override // org.telegram.tgnet.WriteToSocketDelegate
    public final void run() {
        Utilities.d.b(new vl4((zl4) this.b, (byte) 3));
    }

    public /* synthetic */ tx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // an9
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
