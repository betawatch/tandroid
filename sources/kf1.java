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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kf1 extends e {
    public jf1 a;
    public jf1 b;
    public r7 c;
    public stb d;

    public final void Z() {
        String str;
        TLRPC.User f = ygc.h(this.currentAccount).f();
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
            TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
            if (X1 != null) {
                X1.first_name = updateprofile.first_name;
                X1.last_name = updateprofile.last_name;
            }
            ygc.h(this.currentAccount).u(true);
            es7.f(this.currentAccount).k(es7.j0, new Object[0]);
            es7.f(this.currentAccount).k(2, 1);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new og2((byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        stb stbVar = this.d;
        uub.l(this.actionBar, 3, wtb.f8, stbVar);
        final byte b = 1;
        uub.l(this.actionBar, 1, wtb.v8, stbVar);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(qf6.M0(2131751221, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 18));
        this.c = this.actionBar.w().h(1, R.drawable.ic_ab_done, pl.M(56.0f), qf6.M0(2131751311, null));
        TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ygc.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new p8((byte) 22));
        final byte b2 = 0;
        jf1 jf1Var = new jf1(this, context, (byte) 0);
        this.a = jf1Var;
        jf1Var.setTextSize(1, 18.0f);
        jf1 jf1Var2 = this.a;
        int i = wtb.H6;
        uub.D(jf1Var2, i, stbVar);
        jf1 jf1Var3 = this.a;
        int i2 = wtb.G6;
        uub.X(jf1Var3, i2, stbVar);
        this.a.setBackgroundDrawable(null);
        jf1 jf1Var4 = this.a;
        int i3 = wtb.k6;
        int i4 = wtb.l6;
        int i5 = wtb.p7;
        uub.F(jf1Var4, i3, i4, i5, stbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        this.a.setGravity(qf6.a0 ? 5 : 3);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(qf6.M0(2131750646, null));
        uub.v(this.a, i2, stbVar);
        this.a.setCursorSize(pl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, sye.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: if1
            public final /* synthetic */ kf1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b2;
                kf1 kf1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            kf1Var.b.requestFocus();
                            jf1 jf1Var5 = kf1Var.b;
                            jf1Var5.setSelection(jf1Var5.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            kf1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        jf1 jf1Var5 = new jf1(this, context, (byte) 1);
        this.b = jf1Var5;
        jf1Var5.setTextSize(1, 18.0f);
        uub.D(this.b, i, stbVar);
        uub.X(this.b, i2, stbVar);
        this.b.setBackgroundDrawable(null);
        uub.F(this.b, i3, i4, i5, stbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        this.b.setGravity(qf6.a0 ? 5 : 3);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(qf6.M0(2131748775, null));
        uub.v(this.b, i2, stbVar);
        this.b.setCursorSize(pl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, sye.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: if1
            public final /* synthetic */ kf1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b;
                kf1 kf1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            kf1Var.b.requestFocus();
                            jf1 jf1Var52 = kf1Var.b;
                            jf1Var52.setSelection(jf1Var52.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            kf1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            jf1 jf1Var6 = this.a;
            jf1Var6.setSelection(jf1Var6.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final stb getResourceProvider() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        jf1 jf1Var = this.a;
        int i = wtb.k6;
        arrayList.add(new wub(jf1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        jf1 jf1Var2 = this.a;
        int i2 = wtb.l6;
        arrayList.add(new wub(jf1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (ah7.e1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.requestFocus();
        pl.G3(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            pl.f3(new ts0(this, (byte) 24), 100L);
        }
    }
}
