// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hh1 extends e {
    public gh1 a;
    public p04 b;
    public r3b c;
    public mfa d;
    public bqd e;
    public int f;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.U6));
        hashSet.add(Integer.valueOf(fqd.X5));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.B6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        gh1 gh1Var;
        bqd bqdVar = this.e;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131751187, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.D(1, oo6.M0(2131751277, null), null, null);
        TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(aee.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = aee.h(this.currentAccount).f();
        }
        TLRPC.User user = b2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 9);
        t1Var.setOrientation(1);
        mfa mfaVar = new mfa(context, t1Var, bqdVar, false);
        this.d = mfaVar;
        mfaVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        hrd.h(fqd.U6, bqdVar, this.d);
        this.d.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, hyg.c(-1.0f, -1));
        gh1 gh1Var2 = new gh1(this, context, oo6.M0(2131750612, null), bqdVar);
        this.a = gh1Var2;
        int i = fqd.X5;
        hrd.h(i, bqdVar, gh1Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new t6(this, (byte) 4));
        t1Var.addView(this.a, hyg.o(-1, -2));
        p04 p04Var = new p04(context, oo6.M0(2131748671, null), false, false, -1, this.e);
        this.b = p04Var;
        hrd.h(i, bqdVar, p04Var);
        this.b.d.setInputType(49153);
        this.b.d(new fh1(this, b));
        t1Var.addView(this.b, hyg.o(-1, -2));
        if (user != null) {
            this.a.setText(user.first_name);
            o04 o04Var = this.a.d;
            o04Var.setSelection(o04Var.length());
            this.b.setText(user.last_name);
        }
        r3b r3bVar = this.c;
        if (r3bVar != null && (gh1Var = this.a) != null) {
            r3bVar.a(!TextUtils.isEmpty(gh1Var.getText()), false);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bqd getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mfa getScrollViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            oz0.H.a();
            gh1 gh1Var = this.a;
            int i = -this.f;
            this.f = i;
            an.F3(i, gh1Var, null);
            return;
        }
        TLRPC.User f = aee.h(this.currentAccount).f();
        if (f != null && this.b.getText() != null && this.a.getText() != null) {
            String charSequence = this.a.getText().toString();
            String charSequence2 = this.b.getText().toString();
            String str2 = f.first_name;
            if (str2 == null || !str2.equals(charSequence) || (str = f.last_name) == null || !str.equals(charSequence2)) {
                xtc xtcVar = new xtc();
                xtcVar.first_name = charSequence;
                f.first_name = charSequence;
                xtcVar.last_name = charSequence2;
                f.last_name = charSequence2;
                TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(aee.h(this.currentAccount).e()));
                if (b2 != null) {
                    b2.first_name = xtcVar.first_name;
                    b2.last_name = xtcVar.last_name;
                }
                aee.h(this.currentAccount).u(true);
                q28.f(this.currentAccount).k(q28.l0, new Object[0]);
                q28.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(xtcVar, new bj2((byte) 0));
            }
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h8f onInsetsInternal(View view, h8f h8fVar) {
        h8f onInsetsInternal = super.onInsetsInternal(view, h8fVar);
        int i = h8fVar.a.f(8).d;
        mfa mfaVar = this.d;
        if (mfaVar != null && i > this.mSystemInsets.d) {
            mfaVar.setPadding(mfaVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (wp7.g1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.d.requestFocus();
        an.J3(this.a.d);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            an.i3(new fh1(this, (byte) 0), 100L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
