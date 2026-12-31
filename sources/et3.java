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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class et3 implements lx7, wsa, te, va9, o7, wjf, mb6, e58, ja3, WriteToSocketDelegate, m8, cb9, OnTokenCanceledListener, ek0, hf9, hb9, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ et3(hm2 hm2Var, n9f n9fVar) {
        this.a = (byte) 19;
        this.b = hm2Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        ft3 ft3Var = (ft3) this.b;
        ft3Var.e = qbgVar;
        ut5 J0 = pm.J0(qbgVar, false);
        ut5 J02 = pm.J0(qbgVar, true);
        if (!ft3Var.f.equals(J0) || !ft3Var.h.equals(J02)) {
            pm.m = J0.b;
            pm.n = J0.d;
            ft3Var.f = J0;
            ft3Var.h = J02;
            ft3Var.requestLayout();
        }
        int childCount = ft3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ft3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                fqf.b(childAt, qbgVar);
            }
        }
        ft3Var.invalidate();
        return qbg.b;
    }

    @Override // ja3
    public final void a(ka3 ka3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) ka3Var);
    }

    @Override // va9
    public final void b() {
        ((ky3) this.b).invalidate();
    }

    @Override // e58
    public final void c(g58 g58Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        oia.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (pm.S1()) {
            externalActionActivity.d.e0();
        }
        ws7.e().k(ws7.q0, g58Var);
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        nw4 nw4Var = (nw4) this.b;
        ArrayList arrayList = nw4Var.f0;
        ArrayList arrayList2 = nw4Var.n0;
        if (i < 2 || nw4Var.d0 == null || !(view instanceof jw4)) {
            return false;
        }
        int i2 = i - 2;
        if (nw4Var.g0) {
            if (i2 == 0) {
                return false;
            }
            i2 = i - 3;
        } else if (nw4Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return false;
            }
            i2 -= arrayList.size();
        }
        if (i2 < 0 || i2 >= nw4Var.j0.size()) {
            return false;
        }
        ds6 ds6Var = (ds6) nw4Var.j0.get(i2);
        if (!arrayList2.isEmpty() || nw4Var.U) {
            return false;
        }
        if (arrayList2.contains(ds6Var)) {
            arrayList2.remove(ds6Var);
        } else {
            if (arrayList2.size() + 1 > nw4Var.V) {
                int i3 = -nw4Var.R;
                nw4Var.R = i3;
                pm.F3(i3, view, null);
                dy0.H.a();
                return true;
            }
            arrayList2.add(ds6Var);
        }
        pm.a4(nw4Var.d);
        nw4Var.k();
        return true;
    }

    @Override // ek0
    public final long h(long j) {
        return pjf.k((j * r8.e) / 1000000, 0L, ((mm4) this.b).j - 1);
    }

    @Override // mb6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ((ll8) obj).B((ex6) obj2);
                break;
            case 11:
                ((ll8) obj).l((i10) obj2);
                break;
            case 12:
                ((ll8) obj).m((r8f) obj2);
                break;
            case 13:
                ((ll8) obj).x((w43) obj2);
                break;
            case 14:
                ((ll8) obj).B(((y74) obj2).a.Q);
                break;
            case 15:
                ((ll8) obj).M((ij7) obj2);
                break;
            case 16:
                ((ll8) obj).G((wd9) obj2);
                break;
            default:
                ((hm2) obj2).getClass();
                ((sr9) obj).getClass();
                break;
        }
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        rzc rzcVar;
        float f;
        rzc rzcVar2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                z24 z24Var = (z24) obj3;
                aff affVar = (aff) obj;
                View view = (View) obj2;
                v24 v24Var = z24Var.c;
                w34 w34Var = z24Var.J;
                zn0 zn0Var = w34Var.b;
                Object obj4 = affVar.H;
                if (obj4 instanceof szc) {
                    t24 t24Var = (t24) affVar.I;
                    long j = z24Var.d;
                    rzc rzcVar3 = ((szc) obj4).set;
                    long j2 = rzcVar3.id;
                    if (j == j2) {
                        z24Var.d = 0L;
                        rzcVar3 = null;
                    } else {
                        z24Var.d = j2;
                        z24Var.f = t24Var.d;
                        z24Var.e = rzcVar3;
                    }
                    rzcVar = rzcVar3;
                } else {
                    if (obj4 instanceof dpd) {
                        dpd dpdVar = (dpd) obj4;
                        long j3 = z24Var.d;
                        rzc rzcVar4 = dpdVar.set;
                        long j4 = rzcVar4.id;
                        if (j3 == j4) {
                            z24Var.d = 0L;
                        } else {
                            z24Var.d = j4;
                            z24Var.f = dpdVar.documents;
                            z24Var.e = rzcVar4;
                            rzcVar = rzcVar4;
                        }
                    }
                    rzcVar = null;
                }
                int childCount = v24Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    gr4 gr4Var = (gr4) v24Var.getChildAt(i);
                    if (gr4Var != view) {
                        gr4Var.a(false, true);
                    }
                }
                if (z24Var.d != 0 && z24Var.f.size() < z24Var.e.count) {
                    cw6 e0 = cw6.e0(w34Var.g1);
                    rzc rzcVar5 = z24Var.e;
                    a7c a7cVar = new a7c();
                    a7cVar.id = rzcVar5.id;
                    a7cVar.access_hash = rzcVar5.access_hash;
                    dpd o0 = e0.o0(a7cVar, false);
                    if (o0 != null) {
                        z24Var.f = o0.documents;
                    }
                }
                TLObject tLObject = (TLObject) affVar.H;
                fr4 fr4Var = w34Var.P;
                ArrayList arrayList = z24Var.f;
                w34Var.H(fr4Var, tLObject, rzcVar, (arrayList == null || arrayList.isEmpty()) ? null : (TLRPC.Document) z24Var.f.get(0), true, zn0Var.e > 0.0f);
                ((gr4) view).a(z24Var.d != 0, true);
                zn0Var.a(z24Var.d != 0, true);
                z24Var.f();
                w34Var.c0.a();
                if (z24Var.d != 0) {
                    v24Var.U1(view);
                    break;
                }
                break;
            case 7:
            default:
                p44 p44Var = (p44) obj3;
                View view2 = (View) obj2;
                if (((aff) obj).d == 1 && p44Var.b != null) {
                    boolean z = !p44Var.c;
                    p44Var.c = z;
                    eq0 eq0Var = p44Var.h;
                    if (eq0Var != null) {
                        eq0Var.a(Boolean.valueOf(z), Boolean.valueOf(p44Var.d), Boolean.valueOf(p44Var.e));
                    }
                    ((vre) view2).setChecked(p44Var.c);
                    p44Var.f.j3.O(true);
                    break;
                }
                break;
            case 8:
                s34 s34Var = (s34) obj3;
                aff affVar2 = (aff) obj;
                View view3 = (View) obj2;
                v24 v24Var2 = s34Var.c;
                w34 w34Var2 = s34Var.U;
                zn0 zn0Var2 = w34Var2.a;
                Object obj5 = affVar2.H;
                if (obj5 instanceof szc) {
                    t24 t24Var2 = (t24) affVar2.I;
                    long j5 = s34Var.d;
                    rzc rzcVar6 = ((szc) obj5).set;
                    f = 0.0f;
                    long j6 = rzcVar6.id;
                    if (j5 == j6) {
                        s34Var.d = 0L;
                        rzcVar6 = null;
                    } else {
                        s34Var.d = j6;
                        s34Var.f = t24Var2.d;
                        s34Var.e = rzcVar6;
                    }
                    rzcVar2 = rzcVar6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof dpd) {
                        dpd dpdVar2 = (dpd) obj5;
                        long j7 = s34Var.d;
                        rzcVar2 = dpdVar2.set;
                        long j8 = rzcVar2.id;
                        if (j7 == j8) {
                            s34Var.d = 0L;
                        } else {
                            s34Var.d = j8;
                            s34Var.f = dpdVar2.documents;
                            s34Var.e = rzcVar2;
                        }
                    }
                    rzcVar2 = null;
                }
                int childCount2 = v24Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    gr4 gr4Var2 = (gr4) v24Var2.getChildAt(i2);
                    if (gr4Var2 != view3) {
                        gr4Var2.a(false, true);
                    }
                }
                if (s34Var.d != 0 && s34Var.f.size() < s34Var.e.count) {
                    cw6 e02 = cw6.e0(w34Var2.g1);
                    rzc rzcVar7 = s34Var.e;
                    a7c a7cVar2 = new a7c();
                    a7cVar2.id = rzcVar7.id;
                    a7cVar2.access_hash = rzcVar7.access_hash;
                    dpd o02 = e02.o0(a7cVar2, false);
                    if (o02 != null) {
                        s34Var.f = o02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) affVar2.H;
                fr4 fr4Var2 = w34Var2.R;
                ArrayList arrayList2 = s34Var.f;
                w34Var2.H(fr4Var2, tLObject2, rzcVar2, (arrayList2 == null || arrayList2.isEmpty()) ? null : (TLRPC.Document) s34Var.f.get(0), false, zn0Var2.e > f);
                ((gr4) view3).a(s34Var.d != 0, true);
                zn0Var2.a(s34Var.d != 0, true);
                s34Var.f();
                w34Var2.K0.a();
                if (s34Var.d != 0) {
                    v24Var2.U1(view3);
                    break;
                }
                break;
        }
    }

    @Override // wsa
    public final void k(ssa ssaVar, float f, float f2) {
        ((bw3) this.b).i(ssaVar, f, f2);
    }

    @Override // o7
    public final void l(int i) {
        ArrayList arrayList;
        String str;
        l04 l04Var = (l04) this.b;
        Pattern pattern = l04.O1;
        e eVar = l04Var.l1;
        c04 c04Var = l04Var.n1;
        if (c04Var == null || (arrayList = c04Var.b) == null || arrayList.isEmpty()) {
            return;
        }
        dpd dpdVar = (dpd) c04Var.b.get(0);
        rzc rzcVar = dpdVar.set;
        if (rzcVar == null || !rzcVar.emojis) {
            str = "https://" + gg7.w1(l04Var.a).S2 + "/addstickers/" + dpdVar.set.short_name;
        } else {
            str = "https://" + gg7.w1(l04Var.a).S2 + "/addemoji/" + dpdVar.set.short_name;
        }
        String str2 = str;
        if (i != 1) {
            if (i == 2) {
                try {
                    pm.g(str2);
                    new j41((FrameLayout) l04Var.b, l04Var.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            return;
        }
        Context parentActivity = eVar != null ? eVar.getParentActivity() : null;
        if (parentActivity == null) {
            parentActivity = l04Var.getContext();
        }
        v vVar = new v((KeyEvent.Callback) l04Var, parentActivity, str2, str2, l04Var.K0, (byte) 3);
        if (eVar != null) {
            eVar.showDialog(vVar);
        } else {
            vVar.show();
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        yg4 yg4Var = (yg4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && yg4Var.y.isShowing()) {
            yg4Var.y.d(true);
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
        ((u13) this.b).invoke(obj);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((gw3) obj).a.d.p();
                break;
            case 7:
                cw6 e0 = cw6.e0(((p34) obj).w.g1);
                e0.getConnectionsManager().sendRequest(new r7e(), new ys6(e0, (byte) 2));
                break;
            default:
                ((rg7) obj).run();
                break;
        }
    }

    @Override // org.telegram.tgnet.WriteToSocketDelegate
    public final void run() {
        Utilities.d.b(new ag4((eg4) this.b, (byte) 3));
    }

    @Override // hf9
    public final void s(long j, h48 h48Var) {
        p7h.a(j, h48Var, ((st4) this.b).K);
    }

    public /* synthetic */ et3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cb9
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
