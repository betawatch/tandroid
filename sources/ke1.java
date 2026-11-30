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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ke1 extends e {
    public je1 a;
    public je1 b;
    public r7 c;
    public trb d;

    public final void Y() {
        String str;
        TLRPC.User f = wec.h(this.currentAccount).f();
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
            TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(wec.h(this.currentAccount).e()));
            if (X1 != null) {
                X1.first_name = updateprofile.first_name;
                X1.last_name = updateprofile.last_name;
            }
            wec.h(this.currentAccount).u(true);
            lq7.f(this.currentAccount).k(lq7.j0, new Object[0]);
            lq7.f(this.currentAccount).k(2, 1);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new hf2((byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        trb trbVar = this.d;
        vsb.l(this.actionBar, 3, xrb.f8, trbVar);
        final byte b = 1;
        vsb.l(this.actionBar, 1, xrb.v8, trbVar);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(xd6.M0(2131751221, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 18));
        this.c = this.actionBar.t().h(1, R.drawable.ic_ab_done, hl.M(56.0f), xd6.M0(2131751311, null));
        TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(wec.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = wec.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new p8((byte) 22));
        final byte b2 = 0;
        je1 je1Var = new je1(this, context, (byte) 0);
        this.a = je1Var;
        je1Var.setTextSize(1, 18.0f);
        je1 je1Var2 = this.a;
        int i = xrb.H6;
        vsb.D(je1Var2, i, trbVar);
        je1 je1Var3 = this.a;
        int i2 = xrb.G6;
        vsb.X(je1Var3, i2, trbVar);
        this.a.setBackgroundDrawable(null);
        je1 je1Var4 = this.a;
        int i3 = xrb.k6;
        int i4 = xrb.l6;
        int i5 = xrb.p7;
        vsb.F(je1Var4, i3, i4, i5, trbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        this.a.setGravity(xd6.a0 ? 5 : 3);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(xd6.M0(2131750646, null));
        vsb.v(this.a, i2, trbVar);
        this.a.setCursorSize(hl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, rwe.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ie1
            public final /* synthetic */ ke1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b2;
                ke1 ke1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            ke1Var.b.requestFocus();
                            je1 je1Var5 = ke1Var.b;
                            je1Var5.setSelection(je1Var5.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            ke1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        je1 je1Var5 = new je1(this, context, (byte) 1);
        this.b = je1Var5;
        je1Var5.setTextSize(1, 18.0f);
        vsb.D(this.b, i, trbVar);
        vsb.X(this.b, i2, trbVar);
        this.b.setBackgroundDrawable(null);
        vsb.F(this.b, i3, i4, i5, trbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        this.b.setGravity(xd6.a0 ? 5 : 3);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(xd6.M0(2131748778, null));
        vsb.v(this.b, i2, trbVar);
        this.b.setCursorSize(hl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, rwe.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ie1
            public final /* synthetic */ ke1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b;
                ke1 ke1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            ke1Var.b.requestFocus();
                            je1 je1Var52 = ke1Var.b;
                            je1Var52.setSelection(je1Var52.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            ke1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            je1 je1Var6 = this.a;
            je1Var6.setSelection(je1Var6.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final trb getResourceProvider() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je1 je1Var = this.a;
        int i = xrb.k6;
        arrayList.add(new xsb(je1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        je1 je1Var2 = this.a;
        int i2 = xrb.l6;
        arrayList.add(new xsb(je1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (ef7.e1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.requestFocus();
        hl.F3(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            hl.e3(new fv0(this, (byte) 22), 100L);
        }
    }
}
