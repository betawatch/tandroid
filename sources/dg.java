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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg implements mu7, mi0, mhc, ed, OnFailureListener, lv6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dg(int i, ou7 ou7Var, ki kiVar, li liVar, TextView textView) {
        this.a = i;
        this.b = ou7Var;
        this.c = kiVar;
        this.d = liVar;
        this.e = textView;
    }

    @Override // mi0
    public final void b(ri0 ri0Var, List list) {
        gl.d3(new qt((gk6) this.b, (String) this.c, ri0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // mu7
    public final void e(ou7 ou7Var, int i) {
        ou7 ou7Var2 = (ou7) this.b;
        ki kiVar = (ki) this.c;
        li liVar = (li) this.d;
        TextView textView = (TextView) this.e;
        ij.g(null, null, 0L, this.a, 3, ou7Var2, kiVar, liVar);
        ij.e(textView, ou7Var2, kiVar, liVar);
    }

    @Override // lv6
    public final void f(String str, ArrayList arrayList) {
        ckb ckbVar = (ckb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == ckbVar.L) {
            ckbVar.J = (byte) 1;
            ckbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                kv6 kv6Var = (kv6) obj;
                if (!hashSet.contains(kv6Var.a)) {
                    hashSet.add(kv6Var.a);
                    arrayList2.add(kv6Var);
                }
            }
            if (arrayList2.isEmpty()) {
                ckbVar.x = null;
                ckbVar.y = true;
                ckbVar.f();
                return;
            }
            ckbVar.y = false;
            ckbVar.w = false;
            ckbVar.b();
            hdb hdbVar = ckbVar.d;
            if (hdbVar != null) {
                hdbVar.setVisibility(0);
            }
            ckbVar.a0 = gl.M(10.0f);
            ckbVar.x = arrayList;
            ckbVar.b0 = 0;
            ckbVar.c0 = Integer.valueOf(str2.length());
            hdb hdbVar2 = ckbVar.d;
            if (hdbVar2 != null) {
                hdbVar2.invalidate();
            }
            c30 c30Var = ckbVar.f;
            if (c30Var != null) {
                c30Var.f();
            }
        }
    }

    @Override // mhc
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        bla blaVar = (bla) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        ysb ysbVar = (ysb) this.e;
        View view = (View) obj;
        x1b x1bVar = blaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || blaVar.P) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= x1bVar.d().size()) {
                i = -1;
                tL_starGiftCollection = null;
                break;
            }
            if (((TL_stars.TL_starGiftCollection) x1bVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                tL_starGiftCollection = (TL_stars.TL_starGiftCollection) x1bVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = bh3.q(fg7.s1(i3).b2(blaVar.c));
        boolean h = x1bVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        ix5 K = ix5.K(eVar, view);
        K.Z(new fy8(blaVar));
        K.l(R.drawable.menu_gift_add, ve6.M0(2131750189, null), new xx8(blaVar, (byte) 2), h);
        K.l(R.drawable.msg_share, ve6.M0(2131750185, null), new qt(blaVar, i3, q, tL_starGiftCollection, context, ysbVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, ve6.M0(2131750187, null), new is8(blaVar, tL_starGiftCollection, (byte) 21), h);
        K.l(R.drawable.tabs_reorder, ve6.M0(2131750186, null), new xx8(blaVar, (byte) 1), h);
        K.m(R.drawable.msg_delete, new k95(blaVar, i, tL_starGiftCollection, (byte) 28), ve6.M0(2131750188, null), h, true);
        blaVar.J = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        l8b l8bVar = (l8b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        oe8 oe8Var = (oe8) this.d;
        u61 u61Var = (u61) this.e;
        l8bVar.y = false;
        ae4.g(exc, true);
        if ((exc instanceof wj7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && l8bVar.isAttachedToWindow()) {
            gl.e3(new qka((Object) l8bVar, (Object) bitmap, i, (Object) oe8Var, (byte) 4), 2000L);
        } else {
            u61Var.a(new ArrayList());
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        bza bzaVar = (bza) this.b;
        Context context = (Context) this.c;
        ysb ysbVar = (ysb) this.d;
        lhc lhcVar = (lhc) this.e;
        gt0 gt0Var = bzaVar.k;
        oj ojVar = oj.b;
        if (gt0Var != null && bzaVar.t == ojVar) {
            hdVar.dismiss();
            bzaVar.k.run();
            return;
        }
        zya zyaVar = (zya) bzaVar.r.get(bzaVar.t);
        if (zyaVar != null) {
            nj njVar = zyaVar.c;
            i2b u = i2b.u(this.a, bzaVar.t);
            nj m = u.e ? nj.m(u.m()) : null;
            if (m == null || njVar.b <= m.b) {
                x01 x01Var = bzaVar.o;
                if (x01Var != null) {
                    x01Var.a(false);
                    bzaVar.o = null;
                }
                lhcVar.a(zyaVar, hdVar.g(i, true, true));
                return;
            }
            oj ojVar2 = bzaVar.t;
            if (ojVar2 == oj.a) {
                new b4b(context, ysbVar, njVar.a(), 14, null, null, 0L).show();
            } else if (ojVar2 == ojVar) {
                new umb(context, ysbVar, njVar, null).show();
            }
        }
    }

    public /* synthetic */ dg(gk6 gk6Var, String str, String str2, String str3, int i) {
        this.b = gk6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ dg(l8b l8bVar, Bitmap bitmap, int i, oe8 oe8Var, u61 u61Var) {
        this.b = l8bVar;
        this.c = bitmap;
        this.a = i;
        this.d = oe8Var;
        this.e = u61Var;
    }

    public /* synthetic */ dg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
