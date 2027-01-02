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
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur3 implements vu7, aoa, te, e79, o7, vjf, j96, o28, e93, WriteToSocketDelegate, m8, l79, OnTokenCanceledListener, dk0, ob9, q79, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ur3(ll2 ll2Var, o9f o9fVar) {
        this.a = (byte) 19;
        this.b = ll2Var;
    }

    @Override // e93
    public final void a(f93 f93Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) f93Var);
    }

    @Override // e79
    public final void b() {
        ((xw3) this.b).invalidate();
    }

    @Override // o28
    public final void c(q28 q28Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        yda.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (pm.S1()) {
            externalActionActivity.d.e0();
        }
        jq7.e().k(jq7.q0, q28Var);
    }

    @Override // q79
    public final boolean f(int i, View view) {
        tu4 tu4Var = (tu4) this.b;
        ArrayList arrayList = tu4Var.f0;
        ArrayList arrayList2 = tu4Var.n0;
        if (i < 2 || tu4Var.d0 == null || !(view instanceof pu4)) {
            return false;
        }
        int i2 = i - 2;
        if (tu4Var.g0) {
            if (i2 == 0) {
                return false;
            }
            i2 = i - 3;
        } else if (tu4Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return false;
            }
            i2 -= arrayList.size();
        }
        if (i2 < 0 || i2 >= tu4Var.j0.size()) {
            return false;
        }
        vp6 vp6Var = (vp6) tu4Var.j0.get(i2);
        if (!arrayList2.isEmpty() || tu4Var.U) {
            return false;
        }
        if (arrayList2.contains(vp6Var)) {
            arrayList2.remove(vp6Var);
        } else {
            if (arrayList2.size() + 1 > tu4Var.V) {
                int i3 = -tu4Var.R;
                tu4Var.R = i3;
                pm.F3(i3, view, null);
                yx0.H.a();
                return true;
            }
            arrayList2.add(vp6Var);
        }
        pm.a4(tu4Var.d);
        tu4Var.k();
        return true;
    }

    @Override // dk0
    public final long g(long j) {
        return ojf.k((j * r8.e) / 1000000, 0L, ((tk4) this.b).j - 1);
    }

    @Override // aoa
    public final void h(wna wnaVar, float f, float f2) {
        ((su3) this.b).i(wnaVar, f, f2);
    }

    @Override // j96
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ((ri8) obj).B((xu6) obj2);
                break;
            case 11:
                ((ri8) obj).n((h10) obj2);
                break;
            case 12:
                ((ri8) obj).o((u8f) obj2);
                break;
            case 13:
                ((ri8) obj).x((t33) obj2);
                break;
            case 14:
                ((ri8) obj).B(((g64) obj2).a.Q);
                break;
            case 15:
                ((ri8) obj).M((tg7) obj2);
                break;
            case 16:
                ((ri8) obj).G((da9) obj2);
                break;
            default:
                ((ll2) obj2).getClass();
                ((ln9) obj).getClass();
                break;
        }
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        uzc uzcVar;
        float f;
        uzc uzcVar2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                h14 h14Var = (h14) obj3;
                zef zefVar = (zef) obj;
                View view = (View) obj2;
                e14 e14Var = h14Var.c;
                d24 d24Var = h14Var.J;
                wn0 wn0Var = d24Var.b;
                Object obj4 = zefVar.H;
                if (obj4 instanceof vzc) {
                    c14 c14Var = (c14) zefVar.I;
                    long j = h14Var.d;
                    uzc uzcVar3 = ((vzc) obj4).set;
                    long j2 = uzcVar3.id;
                    if (j == j2) {
                        h14Var.d = 0L;
                        uzcVar3 = null;
                    } else {
                        h14Var.d = j2;
                        h14Var.f = c14Var.d;
                        h14Var.e = uzcVar3;
                    }
                    uzcVar = uzcVar3;
                } else {
                    if (obj4 instanceof jpd) {
                        jpd jpdVar = (jpd) obj4;
                        long j3 = h14Var.d;
                        uzc uzcVar4 = jpdVar.set;
                        long j4 = uzcVar4.id;
                        if (j3 == j4) {
                            h14Var.d = 0L;
                        } else {
                            h14Var.d = j4;
                            h14Var.f = jpdVar.documents;
                            h14Var.e = uzcVar4;
                            uzcVar = uzcVar4;
                        }
                    }
                    uzcVar = null;
                }
                int childCount = e14Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    mp4 mp4Var = (mp4) e14Var.getChildAt(i);
                    if (mp4Var != view) {
                        mp4Var.a(false, true);
                    }
                }
                if (h14Var.d != 0 && h14Var.f.size() < h14Var.e.count) {
                    ut6 e0 = ut6.e0(d24Var.g1);
                    uzc uzcVar5 = h14Var.e;
                    k5c k5cVar = new k5c();
                    k5cVar.id = uzcVar5.id;
                    k5cVar.access_hash = uzcVar5.access_hash;
                    jpd o0 = e0.o0(k5cVar, false);
                    if (o0 != null) {
                        h14Var.f = o0.documents;
                    }
                }
                TLObject tLObject = (TLObject) zefVar.H;
                lp4 lp4Var = d24Var.P;
                ArrayList arrayList = h14Var.f;
                d24Var.H(lp4Var, tLObject, uzcVar, (arrayList == null || arrayList.isEmpty()) ? null : (dsb) h14Var.f.get(0), true, wn0Var.e > 0.0f);
                ((mp4) view).a(h14Var.d != 0, true);
                wn0Var.a(h14Var.d != 0, true);
                h14Var.f();
                d24Var.c0.a();
                if (h14Var.d != 0) {
                    e14Var.U1(view);
                    break;
                }
                break;
            case 7:
            default:
                x24 x24Var = (x24) obj3;
                View view2 = (View) obj2;
                if (((zef) obj).d == 1 && x24Var.b != null) {
                    boolean z = !x24Var.c;
                    x24Var.c = z;
                    bq0 bq0Var = x24Var.h;
                    if (bq0Var != null) {
                        bq0Var.a(Boolean.valueOf(z), Boolean.valueOf(x24Var.d), Boolean.valueOf(x24Var.e));
                    }
                    ((ase) view2).setChecked(x24Var.c);
                    x24Var.f.j3.O(true);
                    break;
                }
                break;
            case 8:
                z14 z14Var = (z14) obj3;
                zef zefVar2 = (zef) obj;
                View view3 = (View) obj2;
                e14 e14Var2 = z14Var.c;
                d24 d24Var2 = z14Var.U;
                wn0 wn0Var2 = d24Var2.a;
                Object obj5 = zefVar2.H;
                if (obj5 instanceof vzc) {
                    c14 c14Var2 = (c14) zefVar2.I;
                    long j5 = z14Var.d;
                    uzc uzcVar6 = ((vzc) obj5).set;
                    f = 0.0f;
                    long j6 = uzcVar6.id;
                    if (j5 == j6) {
                        z14Var.d = 0L;
                        uzcVar6 = null;
                    } else {
                        z14Var.d = j6;
                        z14Var.f = c14Var2.d;
                        z14Var.e = uzcVar6;
                    }
                    uzcVar2 = uzcVar6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof jpd) {
                        jpd jpdVar2 = (jpd) obj5;
                        long j7 = z14Var.d;
                        uzcVar2 = jpdVar2.set;
                        long j8 = uzcVar2.id;
                        if (j7 == j8) {
                            z14Var.d = 0L;
                        } else {
                            z14Var.d = j8;
                            z14Var.f = jpdVar2.documents;
                            z14Var.e = uzcVar2;
                        }
                    }
                    uzcVar2 = null;
                }
                int childCount2 = e14Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    mp4 mp4Var2 = (mp4) e14Var2.getChildAt(i2);
                    if (mp4Var2 != view3) {
                        mp4Var2.a(false, true);
                    }
                }
                if (z14Var.d != 0 && z14Var.f.size() < z14Var.e.count) {
                    ut6 e02 = ut6.e0(d24Var2.g1);
                    uzc uzcVar7 = z14Var.e;
                    k5c k5cVar2 = new k5c();
                    k5cVar2.id = uzcVar7.id;
                    k5cVar2.access_hash = uzcVar7.access_hash;
                    jpd o02 = e02.o0(k5cVar2, false);
                    if (o02 != null) {
                        z14Var.f = o02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) zefVar2.H;
                lp4 lp4Var2 = d24Var2.R;
                ArrayList arrayList2 = z14Var.f;
                d24Var2.H(lp4Var2, tLObject2, uzcVar2, (arrayList2 == null || arrayList2.isEmpty()) ? null : (dsb) z14Var.f.get(0), false, wn0Var2.e > f);
                ((mp4) view3).a(z14Var.d != 0, true);
                wn0Var2.a(z14Var.d != 0, true);
                z14Var.f();
                d24Var2.K0.a();
                if (z14Var.d != 0) {
                    e14Var2.U1(view3);
                    break;
                }
                break;
        }
    }

    @Override // o7
    public final void o(int i) {
        ArrayList arrayList;
        String str;
        wy3 wy3Var = (wy3) this.b;
        Pattern pattern = wy3.O1;
        e eVar = wy3Var.l1;
        oy3 oy3Var = wy3Var.n1;
        if (oy3Var == null || (arrayList = oy3Var.b) == null || arrayList.isEmpty()) {
            return;
        }
        jpd jpdVar = (jpd) oy3Var.b.get(0);
        uzc uzcVar = jpdVar.set;
        if (uzcVar == null || !uzcVar.emojis) {
            str = "https://" + rd7.w1(wy3Var.a).S2 + "/addstickers/" + jpdVar.set.short_name;
        } else {
            str = "https://" + rd7.w1(wy3Var.a).S2 + "/addemoji/" + jpdVar.set.short_name;
        }
        String str2 = str;
        if (i != 1) {
            if (i == 2) {
                try {
                    pm.g(str2);
                    new d41((FrameLayout) wy3Var.b, wy3Var.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            }
            return;
        }
        Context parentActivity = eVar != null ? eVar.getParentActivity() : null;
        if (parentActivity == null) {
            parentActivity = wy3Var.getContext();
        }
        v vVar = new v((KeyEvent.Callback) wy3Var, parentActivity, str2, str2, wy3Var.K0, (byte) 3);
        if (eVar != null) {
            eVar.showDialog(vVar);
        } else {
            vVar.show();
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
        ((r03) this.b).invoke(obj);
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        ff4 ff4Var = (ff4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ff4Var.y.isShowing()) {
            ff4Var.y.d(true);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((zu3) ((ya3) obj).b).d.p();
                break;
            case 7:
                ut6 e0 = ut6.e0(((w14) obj).w.g1);
                e0.getConnectionsManager().sendRequest(new w7e(), new qq6(e0, (byte) 3));
                break;
            default:
                ((ce7) obj).run();
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        vr3 vr3Var = (vr3) this.b;
        vr3Var.e = mbgVar;
        wr5 J0 = pm.J0(mbgVar, false);
        wr5 J02 = pm.J0(mbgVar, true);
        if (!vr3Var.f.equals(J0) || !vr3Var.h.equals(J02)) {
            pm.m = J0.b;
            pm.n = J0.d;
            vr3Var.f = J0;
            vr3Var.h = J02;
            vr3Var.requestLayout();
        }
        int childCount = vr3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = vr3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                eqf.b(childAt, mbgVar);
            }
        }
        vr3Var.invalidate();
        return mbg.b;
    }

    @Override // org.telegram.tgnet.WriteToSocketDelegate
    public final void run() {
        Utilities.d.b(new he4((le4) this.b, (byte) 3));
    }

    @Override // ob9
    public final void t(long j, r18 r18Var) {
        p7h.a(j, r18Var, ((yr4) this.b).K);
    }

    public /* synthetic */ ur3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // l79
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
