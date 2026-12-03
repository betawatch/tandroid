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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ee2 {
    public final a8 a;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final ce2 f;
    public final int g;
    public m8 h;
    public final de2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public ee2(Context context, int i, mo8 mo8Var, boolean z, final de2 de2Var, stb stbVar) {
        final byte b = 1;
        this.g = i;
        this.i = de2Var;
        final byte b2 = 0;
        ce2 ce2Var = new ce2(z ? R.drawable.popup_fixed_alert : 0, 0, stbVar, context);
        ce2Var.U = new Path();
        this.f = ce2Var;
        ce2Var.setFitItems(true);
        if (mo8Var != null) {
            a8 c = r7.c(false, false, ce2Var, R.drawable.msg_arrow_back, pf6.M0(2131753741, null), false, stbVar);
            this.a = c;
            c.setOnClickListener(new u70(mo8Var, (byte) 1));
        }
        a8 c2 = r7.c(false, false, ce2Var, R.drawable.msg_tone_on, pf6.M0(2131744990, null), false, stbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b3) {
                    case 0:
                        ee2Var.a();
                        de2Var2.q();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.s(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.s(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 4:
                        ee2Var.a();
                        ol.d3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.i();
                        ee2Var.a();
                        break;
                }
            }
        });
        a8 c3 = r7.c(false, false, ce2Var, R.drawable.msg_mute_1h, pf6.M0(2131748054, null), false, stbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b3) {
                    case 0:
                        ee2Var.a();
                        de2Var2.q();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.s(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.s(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 4:
                        ee2Var.a();
                        ol.d3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.i();
                        ee2Var.a();
                        break;
                }
            }
        });
        a8 c4 = r7.c(false, false, ce2Var, R.drawable.msg_mute_1h, pf6.M0(2131748054, null), false, stbVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b32) {
                    case 0:
                        ee2Var.a();
                        de2Var2.q();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.s(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.s(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 4:
                        ee2Var.a();
                        ol.d3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.i();
                        ee2Var.a();
                        break;
                }
            }
        });
        r7.c(false, false, ce2Var, R.drawable.msg_mute_period, pf6.M0(2131748051, null), false, stbVar).setOnClickListener(new ae2(this, context, stbVar, i, de2Var, (byte) 0));
        final byte b4 = 3;
        r7.c(false, false, ce2Var, R.drawable.msg_customize, pf6.M0(2131747631, null), false, stbVar).setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b32) {
                    case 0:
                        ee2Var.a();
                        de2Var2.q();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.s(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.s(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 4:
                        ee2Var.a();
                        ol.d3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.i();
                        ee2Var.a();
                        break;
                }
            }
        });
        a8 c5 = r7.c(false, false, ce2Var, 0, "", false, stbVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b32) {
                    case 0:
                        ee2Var.a();
                        de2Var2.q();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.s(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.s(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 4:
                        ee2Var.a();
                        ol.d3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.i();
                        ee2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        vub.h(xtb.H8, stbVar, frameLayout);
        ce2Var.a(frameLayout, tye.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(ol.M(13.0f), ol.M(8.0f), ol.M(13.0f), ol.M(8.0f));
        textView.setTextSize(1, 13.0f);
        vub.X(textView, xtb.E8, stbVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        ce2Var.a(textView, tye.o(-2, -2));
        int i2 = xtb.I5;
        eg0 Y = xtb.Y(xtb.v0(i2, stbVar), 0, 6);
        rub M = vub.M(i2);
        textView.setBackground(Y);
        vub.j(textView, Y, null, M, stbVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b32) {
                    case 0:
                        ee2Var.a();
                        de2Var2.q();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.s(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.s(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 4:
                        ee2Var.a();
                        ol.d3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.i();
                        ee2Var.a();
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
            sb.append(pf6.M0(2131745407, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(pf6.M0(2131745406, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(pf6.M0(2131745405, null));
        }
        return pf6.a0("MuteForButton", null, 2131748052, sb.toString());
    }

    public static void c(a8 a8Var, int i) {
        int w0 = xtb.w0(null, i, false);
        a8Var.c(i, i);
        a8Var.h(0.1f, i);
        if (a8Var.getTextView() == null || a8Var.getTextView().getCurrentTextColor() != w0) {
            a8Var.d(w0, w0);
            a8Var.setSelectorColor(xtb.p1(0.1f, w0));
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
            ce2 ce2Var = this.f;
            m8 m8Var = new m8(ce2Var, -2, -2);
            this.h = m8Var;
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            ce2Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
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
                measuredWidth = f - ol.O(8.0f);
                measuredHeight = ol.O(16.0f);
            } else {
                measuredWidth = f - (ce2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = ce2Var.getMeasuredHeight() / 2.0f;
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
            ol.d3(new k40((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = zg7.s1(i4).p2(j, j2, null);
        a8 a8Var = this.c;
        a8 a8Var2 = this.b;
        if (p2) {
            a8Var.j(pf6.M0(2131743489, null), R.drawable.msg_unmute, null);
            i = xtb.x6;
            a8Var2.setVisibility(8);
        } else {
            a8Var.j(pf6.M0(2131748049, null), R.drawable.msg_mute, null);
            int i5 = xtb.q7;
            a8Var2.setVisibility(0);
            if (zg7.s1(i4).q2(j, j2)) {
                a8Var2.j(pf6.M0(2131744992, null), R.drawable.msg_tone_off, null);
            } else {
                a8Var2.j(pf6.M0(2131744990, null), R.drawable.msg_tone_on, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (p2 || this.o) {
            i2 = 0;
            i3 = 0;
        } else {
            SharedPreferences sharedPreferences = zg7.s1(i4).X3;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        a8 a8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            a8Var3.setVisibility(0);
            a8Var3.getImageView().setImageDrawable(pyb.a(i3));
            a8Var3.setText(b(i3));
        } else {
            a8Var3.setVisibility(8);
        }
        a8 a8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            a8Var4.setVisibility(0);
            a8Var4.getImageView().setImageDrawable(pyb.a(i2));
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
            textView.setText(ol.O2(pf6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), xtb.n6, 1, null, null));
        }
    }
}
