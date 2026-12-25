// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gl9 extends e implements r28 {
    public un9 a;
    public cl9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public qqa h;
    public el9 n;

    public gl9() {
        super(null);
        this.d = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(uo6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        un9 un9Var = new un9(context, null);
        this.a = un9Var;
        un9Var.z1();
        this.a.setSectionsDrawBackground(true);
        ((rh3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new bi6());
        un9 un9Var2 = this.a;
        cl9 cl9Var = new cl9(this, context);
        this.b = cl9Var;
        un9Var2.setAdapter(cl9Var);
        this.a.setOnItemClickListener(new nf9(this, (byte) 3));
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        o0();
        return frameLayout;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == v28.e5) {
                this.b.f();
            } else if (i == v28.o5) {
                o0();
                this.b.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return jmf.a(new m30(this, (byte) 16), d7c.X5, d7c.A6, d7c.t6, d7c.c6, d7c.U6, d7c.v6, d7c.j7, d7c.Z5, d7c.a6, d7c.I6, d7c.J6, d7c.K6, d7c.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(View view) {
        int i;
        int i2;
        if (view instanceof rd0) {
            rd0 rd0Var = (rd0) view;
            if (rd0Var.n && !getUserConfig().p()) {
                showDialog(new a19((e) this, 4, true));
                return;
            } else {
                i57.e0(this.currentAccount).e2(rd0Var.f.reaction);
                this.a.getAdapter().m(0, this.a.getAdapter().b());
                return;
            }
        }
        if (view instanceof fl9) {
            fl9 fl9Var = (fl9) view;
            if (this.n == null) {
                oia[] oiaVarArr = new oia[1];
                pn pnVar = fl9Var.a;
                if (pnVar != null) {
                    pnVar.f();
                    fl9Var.b();
                    Rect rect = cn.Q;
                    rect.set(pnVar.getBounds());
                    i2 = (-(fl9Var.getHeight() - rect.centerY())) - cn.M(16.0f);
                    float M = cn.M(324.0f);
                    i = rect.centerX() - ((cn.q.x - cn.M(12.0f)) - ((int) Math.min(M, r4.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                dl9 dl9Var = new dl9(this, this, getParentActivity(), Integer.valueOf(i), fl9Var, oiaVarArr);
                String T = getMediaDataController().T();
                if (T != null && T.startsWith("animated_")) {
                    try {
                        dl9Var.setSelected(Long.valueOf(Long.parseLong(T.substring(9))));
                    } catch (Exception unused) {
                    }
                }
                ArrayList arrayList = getMediaDataController().h;
                ArrayList arrayList2 = new ArrayList(20);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    pl9 pl9Var = new pl9();
                    pl9Var.f = ((TLRPC.TL_availableReaction) arrayList.get(i3)).reaction;
                    arrayList2.add(pl9Var);
                }
                dl9Var.setRecentReactions(arrayList2);
                dl9Var.setSaveState(3);
                dl9Var.x(pnVar, fl9Var);
                el9 el9Var = new el9(this, dl9Var);
                this.n = el9Var;
                oiaVarArr[0] = el9Var;
                el9Var.showAsDropDown(fl9Var, 0, i2, 53);
                oiaVarArr[0].a();
            }
        }
    }

    public final void o0() {
        this.f = 2;
        this.c = true;
        if (!yuc.h(this.currentAccount).p()) {
            this.e = -1;
            this.d = this.f;
        } else {
            this.d = -1;
            int i = this.f;
            this.f = i + 1;
            this.e = i;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        qqa qqaVar = this.h;
        if (qqaVar != null) {
            qqaVar.a();
            this.h = null;
        }
        v28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qqa qqaVar2 = new qqa(notificationCenter, this);
        qqaVar2.b(v28.e5);
        qqaVar2.b(v28.o5);
        this.h = qqaVar2;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qqa qqaVar = this.h;
        if (qqaVar != null) {
            qqaVar.a();
            this.h = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
