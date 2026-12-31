// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ bg(int i, sy0 sy0Var, wue wueVar, LinearLayout linearLayout, long[] jArr, ua7 ua7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = sy0Var;
        this.d = wueVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = ua7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        byte b2 = 2;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                vv7 vv7Var = (vv7) obj3;
                jt2 jt2Var = (jt2) obj2;
                yjf yjfVar = (yjf) obj;
                elb elbVar = new elb();
                elbVar.day = ((vv7) obj5).getValue();
                elbVar.month = ((vv7) obj4).getValue() + 1;
                if (vv7Var.getValue() != i) {
                    elbVar.flags |= 1;
                    elbVar.year = vv7Var.getValue();
                }
                ((sy0) jt2Var.b).z0.run();
                yjfVar.a(elbVar);
                break;
            case 1:
                sy0 sy0Var = (sy0) obj5;
                wue wueVar = (wue) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                ua7 ua7Var = (ua7) obj;
                qu0 g = qu0.g(i);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, zhf.h(i).f());
                wx5 wx5Var = new wx5(sy0Var.b, wueVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList.get(i2);
                    i2++;
                    TLObject tLObject = (TLObject) obj6;
                    if (tLObject instanceof s8d) {
                        j = ((s8d) tLObject).id;
                    } else if (tLObject instanceof iqb) {
                        iqb iqbVar = (iqb) tLObject;
                        if (gd2.V(iqbVar)) {
                            j = -iqbVar.id;
                        }
                    }
                    long j2 = j;
                    wx5Var.f(tLObject, j2 == jArr[0], new bf2((Object) jArr, j2, (Object) ua7Var, (byte) 13));
                }
                wx5Var.t = false;
                wx5Var.s = (short) 0;
                wx5Var.Y(5);
                wx5Var.d0(pm.M(24.0f), 0.0f);
                wx5Var.c0();
                break;
            case 2:
                erf erfVar = (erf) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                m89 m89Var = (m89) obj;
                int currentItem = erfVar.getCurrentItem();
                if (i != currentItem) {
                    m89 m89Var2 = (m89) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    erfVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = m89Var.getX() - ((horizontalScrollView.getWidth() - m89Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(t43.f);
                    duration.addUpdateListener(new k1(horizontalScrollView, scrollX, x, m89Var2, m89Var));
                    duration.start();
                    break;
                }
                break;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (j63) obj3, (Context) obj4);
                String M0 = rf6.M0(2131748434, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131748435, null);
                alertDialog$Builder.j(rf6.M0(2131745552, null), new po(obj5, obj2, obj, this.b, (byte) 3));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 4:
                k61 k61Var = (k61) obj5;
                fyc fycVar = (fyc) obj4;
                sy0[] sy0VarArr = (sy0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!k61Var.U) {
                    k61Var.setLoading(true);
                    sge sgeVar = new sge();
                    sgeVar.canceled = Boolean.FALSE;
                    sgeVar.peer = new q4c();
                    sgeVar.subscription_id = fycVar.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(sgeVar, new kv0(k61Var, sy0VarArr, i3, tLObject2, str));
                    break;
                }
                break;
            default:
                wue wueVar2 = (wue) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                wx5 I = wx5.I(((ep7[]) obj5)[0].c, wueVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(R.drawable.msg_search, rf6.M0(2131742272, null), new i0f((Object) context, i, (Object) wallettransactionArr, (byte) 7), false);
                }
                I.b(R.drawable.wallet_help, rf6.M0(2131742270, null), new ag0(context, wueVar2, b2), false);
                I.d0(0.0f, -pm.M(48.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ bg(k61 k61Var, fyc fycVar, int i, sy0[] sy0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = k61Var;
        this.d = fycVar;
        this.b = i;
        this.e = sy0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public /* synthetic */ bg(vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, int i, jt2 jt2Var, yjf yjfVar) {
        this.a = (byte) 0;
        this.c = vv7Var;
        this.d = vv7Var2;
        this.e = vv7Var3;
        this.b = i;
        this.f = jt2Var;
        this.h = yjfVar;
    }

    public /* synthetic */ bg(erf erfVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, m89 m89Var) {
        this.a = (byte) 2;
        this.c = erfVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = m89Var;
    }

    public /* synthetic */ bg(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
