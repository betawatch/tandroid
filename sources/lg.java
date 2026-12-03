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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg implements cv7, zi0, jic, md, OnFailureListener, dw6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lg(int i, ev7 ev7Var, si siVar, ti tiVar, TextView textView) {
        this.a = i;
        this.b = ev7Var;
        this.c = siVar;
        this.d = tiVar;
        this.e = textView;
    }

    @Override // dw6
    public final void b(String str, ArrayList arrayList) {
        vkb vkbVar = (vkb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == vkbVar.L) {
            vkbVar.J = (byte) 1;
            vkbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cw6 cw6Var = (cw6) obj;
                if (!hashSet.contains(cw6Var.a)) {
                    hashSet.add(cw6Var.a);
                    arrayList2.add(cw6Var);
                }
            }
            if (arrayList2.isEmpty()) {
                vkbVar.x = null;
                vkbVar.y = true;
                vkbVar.f();
                return;
            }
            vkbVar.y = false;
            vkbVar.w = false;
            vkbVar.b();
            aeb aebVar = vkbVar.d;
            if (aebVar != null) {
                aebVar.setVisibility(0);
            }
            vkbVar.a0 = ol.M(10.0f);
            vkbVar.x = arrayList;
            vkbVar.b0 = 0;
            vkbVar.c0 = Integer.valueOf(str2.length());
            aeb aebVar2 = vkbVar.d;
            if (aebVar2 != null) {
                aebVar2.invalidate();
            }
            p30 p30Var = vkbVar.f;
            if (p30Var != null) {
                p30Var.f();
            }
        }
    }

    @Override // cv7
    public final void e(ev7 ev7Var, int i) {
        ev7 ev7Var2 = (ev7) this.b;
        si siVar = (si) this.c;
        ti tiVar = (ti) this.d;
        TextView textView = (TextView) this.e;
        qj.g(null, null, 0L, this.a, 3, ev7Var2, siVar, tiVar);
        qj.e(textView, ev7Var2, siVar, tiVar);
    }

    @Override // zi0
    public final void f(ej0 ej0Var, List list) {
        ol.d3(new du((zk6) this.b, (String) this.c, ej0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // jic
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        qla qlaVar = (qla) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        rtb rtbVar = (rtb) this.e;
        View view = (View) obj;
        r2b r2bVar = qlaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || qlaVar.P) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= r2bVar.d().size()) {
                i = -1;
                tL_starGiftCollection = null;
                break;
            }
            if (((TL_stars.TL_starGiftCollection) r2bVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                tL_starGiftCollection = (TL_stars.TL_starGiftCollection) r2bVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = uh3.q(yg7.s1(i3).b2(qlaVar.c));
        boolean h = r2bVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        by5 K = by5.K(eVar, view);
        K.Z(new wy8(qlaVar));
        K.l(R.drawable.menu_gift_add, of6.M0(2131750189, null), new oy8(qlaVar, (byte) 2), h);
        K.l(R.drawable.msg_share, of6.M0(2131750185, null), new du(qlaVar, i3, q, tL_starGiftCollection, context, rtbVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, of6.M0(2131750187, null), new ms8(qlaVar, tL_starGiftCollection, (byte) 22), h);
        K.l(R.drawable.tabs_reorder, of6.M0(2131750186, null), new oy8(qlaVar, (byte) 1), h);
        K.m(R.drawable.msg_delete, new da5(qlaVar, i, tL_starGiftCollection, (byte) 29), of6.M0(2131750188, null), h, true);
        qlaVar.J = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        uza uzaVar = (uza) this.b;
        Context context = (Context) this.c;
        rtb rtbVar = (rtb) this.d;
        iic iicVar = (iic) this.e;
        st0 st0Var = uzaVar.k;
        wj wjVar = wj.b;
        if (st0Var != null && uzaVar.t == wjVar) {
            pdVar.dismiss();
            uzaVar.k.run();
            return;
        }
        sza szaVar = (sza) uzaVar.r.get(uzaVar.t);
        if (szaVar != null) {
            vj vjVar = szaVar.c;
            b3b u = b3b.u(this.a, uzaVar.t);
            vj m = u.e ? vj.m(u.m()) : null;
            if (m == null || vjVar.b <= m.b) {
                j11 j11Var = uzaVar.o;
                if (j11Var != null) {
                    j11Var.a(false);
                    uzaVar.o = null;
                }
                iicVar.a(szaVar, pdVar.g(i, true, true));
                return;
            }
            wj wjVar2 = uzaVar.t;
            if (wjVar2 == wj.a) {
                new u4b(context, rtbVar, vjVar.a(), 14, null, null, 0L).show();
            } else if (wjVar2 == wjVar) {
                new nnb(context, rtbVar, vjVar, null).show();
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        e9b e9bVar = (e9b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ef8 ef8Var = (ef8) this.d;
        g71 g71Var = (g71) this.e;
        e9bVar.y = false;
        ue4.g(exc, true);
        if ((exc instanceof pk7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && e9bVar.isAttachedToWindow()) {
            ol.e3(new ska((Object) e9bVar, (Object) bitmap, i, (Object) ef8Var, (byte) 5), 2000L);
        } else {
            g71Var.a(new ArrayList());
        }
    }

    public /* synthetic */ lg(zk6 zk6Var, String str, String str2, String str3, int i) {
        this.b = zk6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ lg(e9b e9bVar, Bitmap bitmap, int i, ef8 ef8Var, g71 g71Var) {
        this.b = e9bVar;
        this.c = bitmap;
        this.a = i;
        this.d = ef8Var;
        this.e = g71Var;
    }

    public /* synthetic */ lg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
