// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ud2 {
    public final a8 a;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final sd2 f;
    public final int g;
    public m8 h;
    public final td2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public ud2(Context context, int i, rl8 rl8Var, boolean z, final td2 td2Var, wqb wqbVar) {
        final byte b = 1;
        this.g = i;
        this.i = td2Var;
        final byte b2 = 0;
        sd2 sd2Var = new sd2(z ? R.drawable.popup_fixed_alert : 0, 0, wqbVar, context);
        sd2Var.U = new Path();
        this.f = sd2Var;
        sd2Var.setFitItems(true);
        if (rl8Var != null) {
            a8 c = r7.c(false, false, sd2Var, R.drawable.msg_arrow_back, nd6.M0(2131753717, null), false, wqbVar);
            this.a = c;
            c.setOnClickListener(new x70(rl8Var, (byte) 1));
        }
        a8 c2 = r7.c(false, false, sd2Var, R.drawable.msg_tone_on, nd6.M0(2131744971, null), false, wqbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: pd2
            public final /* synthetic */ ud2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b3) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        break;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        break;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        break;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        break;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        break;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        break;
                }
            }
        });
        a8 c3 = r7.c(false, false, sd2Var, R.drawable.msg_mute_1h, nd6.M0(2131748033, null), false, wqbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: pd2
            public final /* synthetic */ ud2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b3) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        break;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        break;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        break;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        break;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        break;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        break;
                }
            }
        });
        a8 c4 = r7.c(false, false, sd2Var, R.drawable.msg_mute_1h, nd6.M0(2131748033, null), false, wqbVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: pd2
            public final /* synthetic */ ud2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b32) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        break;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        break;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        break;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        break;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        break;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        break;
                }
            }
        });
        r7.c(false, false, sd2Var, R.drawable.msg_mute_period, nd6.M0(2131748030, null), false, wqbVar).setOnClickListener(new qd2(this, context, wqbVar, i, td2Var, (byte) 0));
        final byte b4 = 3;
        r7.c(false, false, sd2Var, R.drawable.msg_customize, nd6.M0(2131747612, null), false, wqbVar).setOnClickListener(new View.OnClickListener(this) { // from class: pd2
            public final /* synthetic */ ud2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b32) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        break;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        break;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        break;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        break;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        break;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        break;
                }
            }
        });
        a8 c5 = r7.c(false, false, sd2Var, 0, "", false, wqbVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: pd2
            public final /* synthetic */ ud2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b32) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        break;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        break;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        break;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        break;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        break;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        asb.h(brb.H8, wqbVar, frameLayout);
        sd2Var.a(frameLayout, dve.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(hm.L(13.0f), hm.L(8.0f), hm.L(13.0f), hm.L(8.0f));
        textView.setTextSize(1, 13.0f);
        asb.X(textView, brb.E8, wqbVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        sd2Var.a(textView, dve.o(-2, -2));
        int i2 = brb.I5;
        hg0 Y = brb.Y(brb.v0(i2, wqbVar), 0, 6);
        wrb M = asb.M(i2);
        textView.setBackground(Y);
        asb.j(textView, Y, null, M, wqbVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: pd2
            public final /* synthetic */ ud2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b32) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        break;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        break;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        break;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        break;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        break;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        break;
                }
            }
        });
    }

    public static String b(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = (i3 - (i4 * 3600)) / 60;
        if (i2 != 0) {
            sb.append(i2);
            sb.append(nd6.M0(2131745388, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(nd6.M0(2131745387, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(nd6.M0(2131745386, null));
        }
        return nd6.a0("MuteForButton", null, 2131748031, sb.toString());
    }

    public static void c(a8 a8Var, int i) {
        int w0 = brb.w0(null, i, false);
        a8Var.c(i, i);
        a8Var.h(0.1f, i);
        if (a8Var.getTextView() == null || a8Var.getTextView().getCurrentTextColor() != w0) {
            a8Var.d(w0, w0);
            a8Var.setSelectorColor(brb.p1(0.1f, w0));
        }
    }

    public final void a() {
        m8 m8Var = this.h;
        if (m8Var != null) {
            m8Var.d(true);
            this.h.d(true);
        }
        this.i.dismiss();
        this.j = System.currentTimeMillis();
    }

    public final void d(e eVar, View view, float f, float f2, boolean z) {
        float measuredWidth;
        float measuredHeight;
        if (eVar.getFragmentView() != null) {
            sd2 sd2Var = this.f;
            m8 m8Var = new m8(sd2Var, -2, -2);
            this.h = m8Var;
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            sd2Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
            this.h.setInputMethodMode(2);
            this.h.getContentView().setFocusableInTouchMode(true);
            while (view != eVar.getFragmentView()) {
                if (view.getParent() == null) {
                    return;
                }
                f += view.getX();
                f2 += view.getY();
                view = (View) view.getParent();
            }
            if (z) {
                measuredWidth = f - hm.N(8.0f);
                measuredHeight = hm.N(16.0f);
            } else {
                measuredWidth = f - (sd2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = sd2Var.getMeasuredHeight() / 2.0f;
            }
            this.h.showAtLocation(eVar.getFragmentView(), 0, (int) measuredWidth, (int) (f2 - measuredHeight));
            this.h.b();
        }
    }

    public final void e(long j, long j2, HashSet hashSet) {
        int i;
        int i2;
        int i3;
        if (System.currentTimeMillis() - this.j < 200) {
            hm.c3(new n40((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean q2 = ye7.t1(i4).q2(j, j2, null);
        a8 a8Var = this.c;
        a8 a8Var2 = this.b;
        if (q2) {
            a8Var.j(nd6.M0(2131743471, null), R.drawable.msg_unmute, null);
            i = brb.x6;
            a8Var2.setVisibility(8);
        } else {
            a8Var.j(nd6.M0(2131748028, null), R.drawable.msg_mute, null);
            int i5 = brb.q7;
            a8Var2.setVisibility(0);
            if (ye7.t1(i4).r2(j, j2)) {
                a8Var2.j(nd6.M0(2131744973, null), R.drawable.msg_tone_off, null);
            } else {
                a8Var2.j(nd6.M0(2131744971, null), R.drawable.msg_tone_on, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (q2 || this.o) {
            i2 = 0;
            i3 = 0;
        } else {
            SharedPreferences sharedPreferences = ye7.t1(i4).X3;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        a8 a8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            a8Var3.setVisibility(0);
            a8Var3.getImageView().setImageDrawable(tvb.a(i3));
            a8Var3.setText(b(i3));
        } else {
            a8Var3.setVisibility(8);
        }
        a8 a8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            a8Var4.setVisibility(0);
            a8Var4.getImageView().setImageDrawable(tvb.a(i2));
            a8Var4.setText(b(i2));
        } else {
            a8Var4.setVisibility(8);
        }
        c(a8Var, i);
        FrameLayout frameLayout = this.m;
        TextView textView = this.n;
        if (hashSet == null || hashSet.isEmpty()) {
            frameLayout.setVisibility(8);
            textView.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(hm.N2(nd6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), brb.n6, 1, null, null));
        }
    }
}
