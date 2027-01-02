// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ff1 extends e {
    public ef1 a;
    public qu3 b;
    public vja c;
    public by9 d;
    public ave e;
    public int f;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.U6));
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.B6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ef1 ef1Var;
        ave aveVar = this.e;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131751187, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.D(1, md6.M0(2131751277, null), null, null);
        w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(yhf.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = yhf.h(this.currentAccount).f();
        }
        w8d w8dVar = b2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 13);
        t1Var.setOrientation(1);
        by9 by9Var = new by9(context, t1Var, aveVar, false);
        this.d = by9Var;
        by9Var.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        fwe.h(eve.U6, aveVar, this.d);
        this.d.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, f2i.c(-1.0f, -1));
        ef1 ef1Var2 = new ef1(this, context, md6.M0(2131750612, null), aveVar);
        this.a = ef1Var2;
        int i = eve.X5;
        fwe.h(i, aveVar, ef1Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new u6(this, (byte) 4));
        t1Var.addView(this.a, f2i.o(-1, -2));
        qu3 qu3Var = new qu3(context, md6.M0(2131748668, null), false, false, -1, this.e);
        this.b = qu3Var;
        fwe.h(i, aveVar, qu3Var);
        this.b.d.setInputType(49153);
        this.b.d(new df1(this, b));
        t1Var.addView(this.b, f2i.o(-1, -2));
        if (w8dVar != null) {
            this.a.setText(w8dVar.first_name);
            pu3 pu3Var = this.a.d;
            pu3Var.setSelection(pu3Var.length());
            this.b.setText(w8dVar.last_name);
        }
        vja vjaVar = this.c;
        if (vjaVar != null && (ef1Var = this.a) != null) {
            vjaVar.a(!TextUtils.isEmpty(ef1Var.getText()), false);
        }
        return this.fragmentView;
    }

    public final void e0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            yx0.H.a();
            ef1 ef1Var = this.a;
            int i = -this.f;
            this.f = i;
            pm.F3(i, ef1Var, null);
            return;
        }
        w8d f = yhf.h(this.currentAccount).f();
        if (f != null && this.b.getText() != null && this.a.getText() != null) {
            String charSequence = this.a.getText().toString();
            String charSequence2 = this.b.getText().toString();
            String str2 = f.first_name;
            if (str2 == null || !str2.equals(charSequence) || (str = f.last_name) == null || !str.equals(charSequence2)) {
                mzd mzdVar = new mzd();
                mzdVar.first_name = charSequence;
                f.first_name = charSequence;
                mzdVar.last_name = charSequence2;
                f.last_name = charSequence2;
                w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(yhf.h(this.currentAccount).e()));
                if (b2 != null) {
                    b2.first_name = mzdVar.first_name;
                    b2.last_name = mzdVar.last_name;
                }
                yhf.h(this.currentAccount).u(true);
                jq7.f(this.currentAccount).k(jq7.l0, new Object[0]);
                jq7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(mzdVar, new gf1((byte) 2));
            }
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final by9 getScrollViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mbg onInsetsInternal(View view, mbg mbgVar) {
        mbg onInsetsInternal = super.onInsetsInternal(view, mbgVar);
        int i = mbgVar.a.f(8).d;
        by9 by9Var = this.d;
        if (by9Var != null && i > this.mSystemInsets.d) {
            by9Var.setPadding(by9Var.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (rd7.g1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.d.requestFocus();
        pm.J3(this.a.d);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            pm.i3(new df1(this, (byte) 0), 100L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
