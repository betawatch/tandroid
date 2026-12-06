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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg implements uw7, fj0, gkc, td, OnFailureListener, vw6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sg(int i, ww7 ww7Var, zi ziVar, aj ajVar, TextView textView) {
        this.a = i;
        this.b = ww7Var;
        this.c = ziVar;
        this.d = ajVar;
        this.e = textView;
    }

    @Override // vw6
    public final void b(String str, ArrayList arrayList) {
        rmb rmbVar = (rmb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == rmbVar.L) {
            rmbVar.J = (byte) 1;
            rmbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uw6 uw6Var = (uw6) obj;
                if (!hashSet.contains(uw6Var.a)) {
                    hashSet.add(uw6Var.a);
                    arrayList2.add(uw6Var);
                }
            }
            if (arrayList2.isEmpty()) {
                rmbVar.x = null;
                rmbVar.y = true;
                rmbVar.f();
                return;
            }
            rmbVar.y = false;
            rmbVar.w = false;
            rmbVar.b();
            zfb zfbVar = rmbVar.d;
            if (zfbVar != null) {
                zfbVar.setVisibility(0);
            }
            rmbVar.a0 = ul.M(10.0f);
            rmbVar.x = arrayList;
            rmbVar.b0 = 0;
            rmbVar.c0 = Integer.valueOf(str2.length());
            zfb zfbVar2 = rmbVar.d;
            if (zfbVar2 != null) {
                zfbVar2.invalidate();
            }
            v30 v30Var = rmbVar.f;
            if (v30Var != null) {
                v30Var.f();
            }
        }
    }

    @Override // gkc
    public final Object f(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        mna mnaVar = (mna) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        nvb nvbVar = (nvb) this.e;
        View view = (View) obj;
        n4b n4bVar = mnaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || mnaVar.Q) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= n4bVar.d().size()) {
                i = -1;
                tL_starGiftCollection = null;
                break;
            }
            if (((TL_stars.TL_starGiftCollection) n4bVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                tL_starGiftCollection = (TL_stars.TL_starGiftCollection) n4bVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = ai3.q(qh7.s1(i3).b2(mnaVar.c));
        boolean h = n4bVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        sy5 K = sy5.K(eVar, view);
        K.Z(new p09(mnaVar));
        byte b = 2;
        K.l(R.drawable.menu_gift_add, fg6.M0(2131750190, null), new h09(mnaVar, b), h);
        K.l(R.drawable.msg_share, fg6.M0(2131750186, null), new ju(mnaVar, i3, q, tL_starGiftCollection, context, nvbVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, fg6.M0(2131750188, null), new zy8(mnaVar, tL_starGiftCollection, b), h);
        K.l(R.drawable.tabs_reorder, fg6.M0(2131750187, null), new h09(mnaVar, (byte) 1), h);
        K.m(R.drawable.msg_delete, new ta5((Object) mnaVar, i, (Object) tL_starGiftCollection, (byte) 29), fg6.M0(2131750189, null), h, true);
        mnaVar.K = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // fj0
    public final void g(kj0 kj0Var, List list) {
        ul.e3(new ju((rl6) this.b, (String) this.c, kj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // uw7
    public final void h(ww7 ww7Var, int i) {
        ww7 ww7Var2 = (ww7) this.b;
        zi ziVar = (zi) this.c;
        aj ajVar = (aj) this.d;
        TextView textView = (TextView) this.e;
        xj.g(null, null, 0L, this.a, 3, ww7Var2, ziVar, ajVar);
        xj.e(textView, ww7Var2, ziVar, ajVar);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        bbb bbbVar = (bbb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ug8 ug8Var = (ug8) this.d;
        m71 m71Var = (m71) this.e;
        bbbVar.y = false;
        if4.g(exc, true);
        if ((exc instanceof hl7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && bbbVar.isAttachedToWindow()) {
            ul.f3(new xla((Object) bbbVar, (Object) bitmap, i, (Object) ug8Var, (byte) 6), 2000L);
        } else {
            m71Var.a(new ArrayList());
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        r1b r1bVar = (r1b) this.b;
        Context context = (Context) this.c;
        nvb nvbVar = (nvb) this.d;
        fkc fkcVar = (fkc) this.e;
        yt0 yt0Var = r1bVar.k;
        dk dkVar = dk.b;
        if (yt0Var != null && r1bVar.t == dkVar) {
            wdVar.dismiss();
            r1bVar.k.run();
            return;
        }
        p1b p1bVar = (p1b) r1bVar.r.get(r1bVar.t);
        if (p1bVar != null) {
            ck ckVar = p1bVar.c;
            x4b u = x4b.u(this.a, r1bVar.t);
            ck m = u.e ? ck.m(u.m()) : null;
            if (m == null || ckVar.b <= m.b) {
                p11 p11Var = r1bVar.o;
                if (p11Var != null) {
                    p11Var.a(false);
                    r1bVar.o = null;
                }
                fkcVar.a(p1bVar, wdVar.j(i, true, true));
                return;
            }
            dk dkVar2 = r1bVar.t;
            if (dkVar2 == dk.a) {
                new q6b(context, nvbVar, ckVar.a(), 14, null, null, 0L).show();
            } else if (dkVar2 == dkVar) {
                new jpb(context, nvbVar, ckVar, null).show();
            }
        }
    }

    public /* synthetic */ sg(rl6 rl6Var, String str, String str2, String str3, int i) {
        this.b = rl6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ sg(bbb bbbVar, Bitmap bitmap, int i, ug8 ug8Var, m71 m71Var) {
        this.b = bbbVar;
        this.c = bitmap;
        this.a = i;
        this.d = ug8Var;
        this.e = m71Var;
    }

    public /* synthetic */ sg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
