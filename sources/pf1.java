// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pf1 extends e {
    public of1 a;
    public of1 b;
    public t7 c;
    public nvb d;

    public final void Z() {
        String str;
        TLRPC.User f = uic.h(this.currentAccount).f();
        if (f == null || this.b.getText() == null || this.a.getText() == null) {
            return;
        }
        String obj = this.a.getText().toString();
        String obj2 = this.b.getText().toString();
        String str2 = f.first_name;
        if (str2 == null || !str2.equals(obj) || (str = f.last_name) == null || !str.equals(obj2)) {
            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
            updateprofile.flags = 3;
            updateprofile.first_name = obj;
            f.first_name = obj;
            updateprofile.last_name = obj2;
            f.last_name = obj2;
            TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(uic.h(this.currentAccount).e()));
            if (X1 != null) {
                X1.first_name = updateprofile.first_name;
                X1.last_name = updateprofile.last_name;
            }
            uic.h(this.currentAccount).u(true);
            yt7.f(this.currentAccount).k(yt7.l0, new Object[0]);
            yt7.f(this.currentAccount).k(2, 1);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new sg2((byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        nvb nvbVar = this.d;
        qwb.l(this.actionBar, 3, svb.f8, nvbVar);
        final byte b = 1;
        qwb.l(this.actionBar, 1, svb.v8, nvbVar);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(fg6.M0(2131751222, null));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 18));
        this.c = this.actionBar.x().h(1, R.drawable.ic_ab_done, ul.M(56.0f), fg6.M0(2131751312, null));
        TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(uic.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = uic.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new r8((byte) 22));
        final byte b2 = 0;
        of1 of1Var = new of1(this, context, (byte) 0);
        this.a = of1Var;
        of1Var.setTextSize(1, 18.0f);
        of1 of1Var2 = this.a;
        int i = svb.H6;
        qwb.D(of1Var2, i, nvbVar);
        of1 of1Var3 = this.a;
        int i2 = svb.G6;
        qwb.X(of1Var3, i2, nvbVar);
        this.a.setBackgroundDrawable(null);
        of1 of1Var4 = this.a;
        int i3 = svb.k6;
        int i4 = svb.l6;
        int i5 = svb.p7;
        qwb.F(of1Var4, i3, i4, i5, nvbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        this.a.setGravity(fg6.a0 ? 5 : 3);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(fg6.M0(2131750647, null));
        qwb.v(this.a, i2, nvbVar);
        this.a.setCursorSize(ul.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, n0f.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: nf1
            public final /* synthetic */ pf1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b2;
                pf1 pf1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            pf1Var.b.requestFocus();
                            of1 of1Var5 = pf1Var.b;
                            of1Var5.setSelection(of1Var5.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            pf1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        of1 of1Var5 = new of1(this, context, (byte) 1);
        this.b = of1Var5;
        of1Var5.setTextSize(1, 18.0f);
        qwb.D(this.b, i, nvbVar);
        qwb.X(this.b, i2, nvbVar);
        this.b.setBackgroundDrawable(null);
        qwb.F(this.b, i3, i4, i5, nvbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        this.b.setGravity(fg6.a0 ? 5 : 3);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(fg6.M0(2131748776, null));
        qwb.v(this.b, i2, nvbVar);
        this.b.setCursorSize(ul.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, n0f.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: nf1
            public final /* synthetic */ pf1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b;
                pf1 pf1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            pf1Var.b.requestFocus();
                            of1 of1Var52 = pf1Var.b;
                            of1Var52.setSelection(of1Var52.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            pf1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            of1 of1Var6 = this.a;
            of1Var6.setSelection(of1Var6.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final nvb getResourceProvider() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        of1 of1Var = this.a;
        int i = svb.k6;
        arrayList.add(new swb(of1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        of1 of1Var2 = this.a;
        int i2 = svb.l6;
        arrayList.add(new swb(of1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (qh7.e1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.requestFocus();
        ul.G3(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            ul.f3(new ys0(this, (byte) 24), 100L);
        }
    }
}
