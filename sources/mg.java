// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg implements nw7, aj0, zjc, nd, OnFailureListener, pw6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mg(int i, pw7 pw7Var, ti tiVar, ui uiVar, TextView textView) {
        this.a = i;
        this.b = pw7Var;
        this.c = tiVar;
        this.d = uiVar;
        this.e = textView;
    }

    @Override // aj0
    public final void b(fj0 fj0Var, List list) {
        pl.e3(new eu((ml6) this.b, (String) this.c, fj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // pw6
    public final void e(String str, ArrayList arrayList) {
        jmb jmbVar = (jmb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == jmbVar.L) {
            jmbVar.J = (byte) 1;
            jmbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ow6 ow6Var = (ow6) obj;
                if (!hashSet.contains(ow6Var.a)) {
                    hashSet.add(ow6Var.a);
                    arrayList2.add(ow6Var);
                }
            }
            if (arrayList2.isEmpty()) {
                jmbVar.x = null;
                jmbVar.y = true;
                jmbVar.f();
                return;
            }
            jmbVar.y = false;
            jmbVar.w = false;
            jmbVar.b();
            qfb qfbVar = jmbVar.d;
            if (qfbVar != null) {
                qfbVar.setVisibility(0);
            }
            jmbVar.a0 = pl.M(10.0f);
            jmbVar.x = arrayList;
            jmbVar.b0 = 0;
            jmbVar.c0 = Integer.valueOf(str2.length());
            qfb qfbVar2 = jmbVar.d;
            if (qfbVar2 != null) {
                qfbVar2.invalidate();
            }
            q30 q30Var = jmbVar.f;
            if (q30Var != null) {
                q30Var.f();
            }
        }
    }

    @Override // zjc
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        ana anaVar = (ana) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        hvb hvbVar = (hvb) this.e;
        View view = (View) obj;
        e4b e4bVar = anaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || anaVar.P) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= e4bVar.d().size()) {
                i = -1;
                tL_starGiftCollection = null;
                break;
            }
            if (((TL_stars.TL_starGiftCollection) e4bVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                tL_starGiftCollection = (TL_stars.TL_starGiftCollection) e4bVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = uh3.q(kh7.s1(i3).b2(anaVar.c));
        boolean h = e4bVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        ny5 K = ny5.K(eVar, view);
        K.Z(new f09(anaVar));
        byte b = 2;
        K.l(R.drawable.menu_gift_add, ag6.M0(2131750189, null), new xz8(anaVar, b), h);
        K.l(R.drawable.msg_share, ag6.M0(2131750185, null), new eu(anaVar, i3, q, tL_starGiftCollection, context, hvbVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, ag6.M0(2131750187, null), new qy8(anaVar, tL_starGiftCollection, b), h);
        K.l(R.drawable.tabs_reorder, ag6.M0(2131750186, null), new xz8(anaVar, (byte) 1), h);
        K.m(R.drawable.msg_delete, new na5(anaVar, i, tL_starGiftCollection, (byte) 29), ag6.M0(2131750188, null), h, true);
        anaVar.J = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // nw7
    public final void i(pw7 pw7Var, int i) {
        pw7 pw7Var2 = (pw7) this.b;
        ti tiVar = (ti) this.c;
        ui uiVar = (ui) this.d;
        TextView textView = (TextView) this.e;
        rj.g(null, null, 0L, this.a, 3, pw7Var2, tiVar, uiVar);
        rj.e(textView, pw7Var2, tiVar, uiVar);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        i1b i1bVar = (i1b) this.b;
        Context context = (Context) this.c;
        hvb hvbVar = (hvb) this.d;
        yjc yjcVar = (yjc) this.e;
        tt0 tt0Var = i1bVar.k;
        xj xjVar = xj.b;
        if (tt0Var != null && i1bVar.t == xjVar) {
            qdVar.dismiss();
            i1bVar.k.run();
            return;
        }
        g1b g1bVar = (g1b) i1bVar.r.get(i1bVar.t);
        if (g1bVar != null) {
            wj wjVar = g1bVar.c;
            o4b u = o4b.u(this.a, i1bVar.t);
            wj m = u.e ? wj.m(u.m()) : null;
            if (m == null || wjVar.b <= m.b) {
                k11 k11Var = i1bVar.o;
                if (k11Var != null) {
                    k11Var.a(false);
                    i1bVar.o = null;
                }
                yjcVar.a(g1bVar, qdVar.g(i, true, true));
                return;
            }
            xj xjVar2 = i1bVar.t;
            if (xjVar2 == xj.a) {
                new h6b(context, hvbVar, wjVar.a(), 14, null, null, 0L).show();
            } else if (xjVar2 == xjVar) {
                new bpb(context, hvbVar, wjVar, null).show();
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        sab sabVar = (sab) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ng8 ng8Var = (ng8) this.d;
        h71 h71Var = (h71) this.e;
        sabVar.y = false;
        ef4.g(exc, true);
        if ((exc instanceof bl7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && sabVar.isAttachedToWindow()) {
            pl.f3(new ama((Object) sabVar, (Object) bitmap, i, (Object) ng8Var, (byte) 5), 2000L);
        } else {
            h71Var.a(new ArrayList());
        }
    }

    public /* synthetic */ mg(ml6 ml6Var, String str, String str2, String str3, int i) {
        this.b = ml6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ mg(sab sabVar, Bitmap bitmap, int i, ng8 ng8Var, h71 h71Var) {
        this.b = sabVar;
        this.c = bitmap;
        this.a = i;
        this.d = ng8Var;
        this.e = h71Var;
    }

    public /* synthetic */ mg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
