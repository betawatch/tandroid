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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ bg(int i, ny0 ny0Var, ave aveVar, LinearLayout linearLayout, long[] jArr, h87 h87Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = ny0Var;
        this.d = aveVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = h87Var;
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
                gt7 gt7Var = (gt7) obj3;
                t25 t25Var = (t25) obj2;
                xjf xjfVar = (xjf) obj;
                wfb wfbVar = new wfb();
                wfbVar.day = ((gt7) obj5).getValue();
                wfbVar.month = ((gt7) obj4).getValue() + 1;
                if (gt7Var.getValue() != i) {
                    wfbVar.flags |= 1;
                    wfbVar.year = gt7Var.getValue();
                }
                ((ny0) t25Var.a).z0.run();
                xjfVar.a(wfbVar);
                break;
            case 1:
                ny0 ny0Var = (ny0) obj5;
                ave aveVar = (ave) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                h87 h87Var = (h87) obj;
                nu0 g = nu0.g(i);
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
                arrayList.add(0, yhf.h(i).f());
                uv5 uv5Var = new uv5(ny0Var.b, aveVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList.get(i2);
                    i2++;
                    TLObject tLObject = (TLObject) obj6;
                    if (tLObject instanceof w8d) {
                        j = ((w8d) tLObject).id;
                    } else if (tLObject instanceof jlb) {
                        jlb jlbVar = (jlb) tLObject;
                        if (lc2.V(jlbVar)) {
                            j = -jlbVar.id;
                        }
                    }
                    long j2 = j;
                    uv5Var.f(tLObject, j2 == jArr[0], new ge2((Object) jArr, j2, (Object) h87Var, (byte) 13));
                }
                uv5Var.t = false;
                uv5Var.s = (short) 0;
                uv5Var.Y(5);
                uv5Var.d0(pm.M(24.0f), 0.0f);
                uv5Var.c0();
                break;
            case 2:
                drf drfVar = (drf) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                y49 y49Var = (y49) obj;
                int currentItem = drfVar.getCurrentItem();
                if (i != currentItem) {
                    y49 y49Var2 = (y49) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    drfVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = y49Var.getX() - ((horizontalScrollView.getWidth() - y49Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(q33.f);
                    duration.addUpdateListener(new k1(horizontalScrollView, scrollX, x, y49Var2, y49Var));
                    duration.start();
                    break;
                }
                break;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (e53) obj3, (Context) obj4);
                String M0 = md6.M0(2131748434, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131748435, null);
                alertDialog$Builder.j(md6.M0(2131745552, null), new po(obj5, obj2, obj, this.b, (byte) 3));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 4:
                e61 e61Var = (e61) obj5;
                iyc iycVar = (iyc) obj4;
                ny0[] ny0VarArr = (ny0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!e61Var.U) {
                    e61Var.setLoading(true);
                    ahe aheVar = new ahe();
                    aheVar.canceled = Boolean.FALSE;
                    aheVar.peer = new a3c();
                    aheVar.subscription_id = iycVar.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(aheVar, new gv0(e61Var, ny0VarArr, i3, tLObject2, str));
                    break;
                }
                break;
            default:
                ave aveVar2 = (ave) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                uv5 I = uv5.I(((qm7[]) obj5)[0].c, aveVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(R.drawable.msg_search, md6.M0(2131742210, null), new m0f((Object) context, i, (Object) wallettransactionArr, (byte) 7), false);
                }
                I.b(R.drawable.wallet_help, md6.M0(2131742208, null), new zf0(context, aveVar2, b2), false);
                I.d0(0.0f, -pm.M(48.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ bg(e61 e61Var, iyc iycVar, int i, ny0[] ny0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = e61Var;
        this.d = iycVar;
        this.b = i;
        this.e = ny0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public /* synthetic */ bg(gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3, int i, t25 t25Var, xjf xjfVar) {
        this.a = (byte) 0;
        this.c = gt7Var;
        this.d = gt7Var2;
        this.e = gt7Var3;
        this.b = i;
        this.f = t25Var;
        this.h = xjfVar;
    }

    public /* synthetic */ bg(drf drfVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, y49 y49Var) {
        this.a = (byte) 2;
        this.c = drfVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = y49Var;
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
