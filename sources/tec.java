// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class tec extends FrameLayout implements hq7, qrb {
    public final trb E;
    public final rb0 F;
    public boolean G;
    public Object H;
    public CharSequence I;
    public CharSequence J;
    public int K;
    public boolean L;
    public String M;
    public String N;
    public int O;
    public TLRPC.FileLocation P;
    public final int Q;
    public int R;
    public int S;
    public boolean T;
    public final h82 U;
    public long V;
    public boolean W;
    public final mb0 a;
    public boolean a0;
    public final xpa b;
    public boolean b0;
    public final xpa c;
    public final ImageView d;
    public final yg2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final ul w;
    public final ul x;
    public ImageView y;

    public tec(int i, int i2, trb trbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = wec.t0;
        this.U = new h82(this);
        this.E = trbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            se4.x(textView, xrb.Ji, trbVar, 1, 14.0f);
            textView.setBackground(prb.f(xrb.Fi, 14.0f));
            textView.setText(xd6.M0(2131754479, null));
            textView.setPadding(hl.M(17.0f), 0, hl.M(17.0f), 0);
            boolean z3 = xd6.a0;
            addView(textView, rwe.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + hl.M(48.0f)) / hl.p);
        } else {
            i3 = 0;
        }
        this.R = xrb.v0(xrb.y6, trbVar);
        this.S = xrb.v0(xrb.Zl, trbVar);
        this.F = new rb0((trb) null);
        mb0 mb0Var = new mb0((byte) 10, context, this);
        this.a = mb0Var;
        mb0Var.setRoundRadius(hl.M(24.0f));
        boolean z4 = xd6.a0;
        addView(mb0Var, rwe.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        xpa xpaVar = new xpa(context);
        this.b = xpaVar;
        vsb.W(xpaVar, xrb.G6, trbVar);
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(16);
        xpaVar.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z5 = xd6.a0;
        int i6 = (z5 ? 5 : 3) | 48;
        if (z5) {
            i4 = (i2 == 2 ? 18 : 0) + 28 + i3;
        } else {
            i4 = i + 64;
        }
        float f = i4;
        if (z5) {
            i5 = i + 64;
        } else {
            i5 = (i2 != 2 ? 0 : 18) + 28 + i3;
        }
        addView(xpaVar, rwe.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new ul(hl.M(20.0f), xpaVar);
        this.x = new ul(hl.M(20.0f), xpaVar);
        xpa xpaVar2 = new xpa(context);
        this.c = xpaVar2;
        xpaVar2.setTextSize(15);
        xpaVar2.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z6 = xd6.a0;
        addView(xpaVar2, rwe.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = xrb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView, i7, trbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = xd6.a0;
        addView(imageView, rwe.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = xd6.a0;
            addView(checkBoxSquare, rwe.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            yg2 yg2Var = new yg2(21, trbVar, context);
            this.e = yg2Var;
            yg2Var.setDrawUnchecked(false);
            yg2Var.setDrawBackgroundAsArc(3);
            yg2Var.b(-1, xrb.d6, xrb.k7);
            boolean z9 = xd6.a0;
            addView(yg2Var, rwe.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            vsb.s(imageView2, xrb.Fi, trbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = xd6.a0;
            addView(imageView2, rwe.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            c3f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            vsb.X(textView2, xrb.li, trbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = xd6.a0;
            addView(textView2, rwe.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? xrb.ui : z ? xrb.ti : (z3 && TextUtils.isEmpty(str)) ? xrb.Fi : xrb.ce;
        trb trbVar = this.E;
        int v0 = xrb.v0(i, trbVar);
        vsb.X(textView, i, trbVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(hl.M(6.0f), hl.M(0.66f), hl.M(6.0f), hl.M(1.0f));
            textView.setTranslationX(hl.M(6.0f));
            ShapeDrawable b0 = xrb.b0(hl.M(32.0f), xrb.p1(0.12f, v0));
            rsb K = vsb.K(0.12f, i);
            textView.setBackground(b0);
            vsb.j(textView, b0, K, null, trbVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(xd6.M0(2131754375, null));
            textView.setPadding(hl.M(6.0f), hl.M(0.66f), hl.M(6.0f), hl.M(1.0f));
            textView.setTranslationX(hl.M(6.0f));
            hf0 Y = xrb.Y(xrb.p1(0.12f, v0), hl.M(32.0f), hl.M(32.0f));
            rsb K2 = vsb.K(0.12f, i);
            textView.setBackground(Y);
            vsb.j(textView, Y, null, K2, trbVar);
            textView.setOnClickListener(onClickListener);
        } else {
            textView.setText(str);
            textView.setPadding(0, 0, 0, 0);
            textView.setTranslationX(0.0f);
            textView.setBackground(null);
            textView.setOnClickListener(onClickListener);
        }
        textView.setVisibility((str != null || z3) ? 0 : 8);
        if (str == null && !z3) {
            h(0, false);
        } else {
            CharSequence text = textView.getText();
            h((int) Math.ceil(textView.getPaint().measureText(text, 0, text.length())), false);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.Zl));
        hashSet.add(Integer.valueOf(xrb.d6));
        hashSet.add(Integer.valueOf(xrb.k7));
        hashSet.add(Integer.valueOf(xrb.ui));
        hashSet.add(Integer.valueOf(xrb.ti));
        hashSet.add(Integer.valueOf(xrb.ce));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        mb0 mb0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mb0Var.getLayoutParams();
        layoutParams.leftMargin = hl.M(xd6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = hl.M(xd6.a0 ? i + 7 : 0.0f);
        mb0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = xd6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = hl.M(i3);
        if (xd6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = hl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = hl.M(xd6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = hl.M(xd6.a0 ? i + 64 + i2 : 28.0f);
        yg2 yg2Var = this.e;
        if (yg2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) yg2Var.getLayoutParams();
            layoutParams4.leftMargin = hl.M(xd6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = hl.M(xd6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        yg2 yg2Var = this.e;
        if (yg2Var != null) {
            if (yg2Var.getVisibility() != 0) {
                yg2Var.setVisibility(0);
            }
            yg2Var.a(z, z2);
            return;
        }
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            if (checkBoxSquare.getVisibility() != 0) {
                checkBoxSquare.setVisibility(0);
            }
            checkBoxSquare.a(z, z2);
        } else {
            ImageView imageView = this.h;
            if (imageView != null) {
                imageView.setVisibility(z ? 0 : 8);
            }
        }
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        xpa xpaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            xpaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && xpaVar != null) {
            try {
                charSequence = bw3.m(charSequence, xpaVar.getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
        }
        this.I = charSequence;
        this.G = !(obj instanceof String);
        this.H = obj;
        this.T = z;
        setWillNotDraw(!z);
        i(0);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            or3.a(canvas, xrb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(ys7 ys7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = ys7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = ys7Var.c <= 0 ? ys7Var.f ? xd6.M0(2131747759, null) : xd6.M0(2131747760, null) : xd6.M0(2131747764, null);
        } else {
            boolean z3 = ys7Var.b;
            int i2 = ys7Var.c;
            int i3 = ys7Var.a;
            int i4 = 2131747575;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747620;
                } else if (z3) {
                    M0 = xd6.M0(2131747637, null);
                }
                M0 = xd6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? xd6.M0(2131747637, null) : xd6.M0(2131747575, null) : currentTime < 3600 ? xd6.a0("WillUnmuteIn", null, 2131742415, xd6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? xd6.a0("WillUnmuteIn", null, 2131742415, xd6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? xd6.a0("WillUnmuteIn", null, 2131742415, xd6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = xd6.M0(2131747613, null);
            }
            if (ys7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (ig3.B(ys7Var.d)) {
            TLRPC.EncryptedChat a1 = ef7.s1(i).a1(Integer.valueOf((int) (ys7Var.d & 4294967295L)));
            if (a1 == null || (X1 = ef7.s1(i).X1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(X1, charSequence, M0, false);
            return;
        }
        if (ig3.D(ys7Var.d)) {
            Object X12 = ef7.s1(i).X1(Long.valueOf(ys7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = ef7.s1(i).M0(Long.valueOf(-ys7Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, acc accVar, boolean z) {
        CharSequence M0;
        long j = accVar.y;
        if (j > 0) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
            String p = jfc.p(X1);
            if (X1 != null) {
                d(X1, null, !TextUtils.isEmpty(p) ? b00.i("@", p) : X1.bot ? xd6.M0(2131753141, null) : X1.contact ? xd6.M0(2131750749, null) : xd6.M0(2131750676, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = ef7.s1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = gd2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? xd6.H(',', "Subscribers", i2) : xd6.H(',', "Members", i2);
            } else {
                M0 = !gd2.t0(M02) ? (!gd2.T(M02) || M02.megagroup) ? xd6.M0(2131748387, null) : xd6.M0(2131752291, null) : (!gd2.T(M02) || M02.megagroup) ? xd6.M0(2131748384, null) : xd6.M0(2131752280, null);
            }
            d(M02, null, M0, z);
        }
    }

    public Object getCurrentObject() {
        return this.H;
    }

    public long getDialogId() {
        return this.V;
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public final void h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i > 0) {
            i += hl.M(6.0f);
        }
        if (xd6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (xd6.a0) {
                i4 = i;
                i = 0;
            } else {
                i4 = 0;
            }
            this.c.setPadding(i4, 0, i, 0);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0351  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.graphics.drawable.Drawable, boolean[], int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(int i) {
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        de0 de0Var;
        rb0 rb0Var;
        boolean z;
        String str2;
        boolean z2;
        int i2;
        TLRPC.UserStatus userStatus;
        TextView textView;
        ImageView imageView;
        boolean z3;
        char c;
        String str3;
        boolean z4;
        TLRPC.FileLocation fileLocation2;
        this.V = 0L;
        this.W = false;
        Object obj = this.H;
        if (obj instanceof TLRPC.User) {
            user = (TLRPC.User) obj;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation3 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            this.V = user.id;
            fileLocation = fileLocation3;
            chat = null;
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat2 = (TLRPC.Chat) obj;
            TLRPC.ChatPhoto chatPhoto = chat2.photo;
            TLRPC.FileLocation fileLocation4 = chatPhoto != null ? chatPhoto.photo_small : null;
            this.V = chat2.id;
            this.W = gd2.Y(chat2);
            fileLocation = fileLocation4;
            chat = chat2;
            user = null;
        } else {
            user = null;
            chat = null;
            fileLocation = null;
        }
        String str4 = "";
        if (i != 0) {
            int i3 = ef7.s5;
            boolean z5 = (i & 2) != 0 && ((fileLocation2 = this.P) == null ? fileLocation != null : !(fileLocation != null && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id));
            if (user != null && !z5 && (i & 4) != 0) {
                TLRPC.UserStatus userStatus2 = user.status;
                if ((userStatus2 != null ? userStatus2.expires : 0) != this.O) {
                    z5 = true;
                }
            }
            if (z5 || this.I != null || this.N == null || (i & 1) == 0) {
                str3 = null;
                z4 = z5;
            } else {
                if (user != null) {
                    str3 = hl.D2(hl.B2(jfc.r(user)));
                } else {
                    str3 = hl.D2(hl.B2(chat == null ? "" : chat.title));
                }
                z4 = z5;
                if (!str3.equals(this.N)) {
                    z4 = true;
                }
            }
            if (!z4) {
                return;
            } else {
                str = str3;
            }
        } else {
            str = null;
        }
        boolean z6 = this.H instanceof String;
        de0 de0Var2 = this.a;
        xpa xpaVar = this.c;
        xpa xpaVar2 = this.b;
        rb0 rb0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) xpaVar2.getLayoutParams()).topMargin = hl.M(19.0f);
            String str5 = (String) this.H;
            str5.getClass();
            char c2 = 65535;
            switch (str5.hashCode()) {
                case -1716307998:
                    if (str5.equals("archived")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1237460524:
                    if (str5.equals("groups")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1197490811:
                    if (str5.equals("non_contacts")) {
                        c = 2;
                        c2 = c;
                        break;
                    }
                    break;
                case -567451565:
                    if (str5.equals("contacts")) {
                        c = 3;
                        c2 = c;
                        break;
                    }
                    break;
                case -268161860:
                    if (str5.equals("new_chats")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 3029900:
                    if (str5.equals("bots")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 3496342:
                    if (str5.equals("read")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 104264043:
                    if (str5.equals("muted")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 151051367:
                    if (str5.equals("existing_chats")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1432626128:
                    if (str5.equals("channels")) {
                        c2 = '\t';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    rb0Var2.f(11);
                    break;
                case 1:
                    rb0Var2.f(6);
                    break;
                case 2:
                    rb0Var2.f(5);
                    break;
                case 3:
                    rb0Var2.f(4);
                    break;
                case 4:
                    rb0Var2.f(24);
                    break;
                case 5:
                    rb0Var2.f(8);
                    break;
                case 6:
                    rb0Var2.f(10);
                    break;
                case 7:
                    rb0Var2.f(9);
                    break;
                case '\b':
                    rb0Var2.f(23);
                    break;
                case '\t':
                    rb0Var2.f(7);
                    break;
            }
            de0Var2.p(null, "50_50", rb0Var2);
            this.J = "";
            rb0Var = rb0Var2;
            de0Var = de0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) xpaVar2.getLayoutParams()).topMargin = hl.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    rb0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.I;
                    int i4 = this.K;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        de0Var = de0Var2;
                        rb0Var = rb0Var2;
                        rb0Var.j(j, charSequence2, null, null);
                    } else {
                        de0Var = de0Var2;
                        long j2 = i4;
                        rb0Var = rb0Var2;
                        rb0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.L && jfc.D(user)) {
                    xpaVar2.l(xd6.M0(2131745621, null), true);
                    xpaVar.l(null, false);
                    rb0Var2.f(1);
                    de0Var2.n(null, "50_50", rb0Var2, user);
                    ((FrameLayout.LayoutParams) xpaVar2.getLayoutParams()).topMargin = hl.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                rb0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.O = userStatus3.expires;
                } else {
                    this.O = 0;
                }
            }
            rb0Var = rb0Var2;
            de0Var = de0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.I;
        trb trbVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = hl.v1(charSequence3, str6, trbVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = bw3.m(charSequence3, xpaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                xpaVar2.l(charSequence3, z3);
            }
            z3 = false;
            xpaVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? jfc.r(user) : hl.D2(hl.B2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String D2 = hl.D2(hl.B2(str));
                this.N = D2;
                str2 = D2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = hl.v1(str2, str7, trbVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = bw3.m(charSequence4, xpaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                xpaVar2.l(charSequence4, z2);
            }
            z2 = false;
            xpaVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? ig3.c(user) : chat != null ? ig3.c(chat) : 0L;
        ul ulVar = this.w;
        if (c3 == 0) {
            ulVar.g(r10, false);
            xpaVar2.setLeftDrawable((Drawable) r10);
        } else {
            ulVar.j(c3, false);
            ulVar.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar)));
            xpaVar2.setLeftDrawable(ulVar);
        }
        int i5 = this.Q;
        if (user != null) {
            ef7.s1(i5);
            if (ef7.F2(user) && !ef7.s1(i5).M3()) {
                if (ig3.f(user.emoji_status) != 0) {
                    long f = ig3.f(user.emoji_status);
                    ul ulVar2 = this.x;
                    ulVar2.j(f, false);
                    ulVar2.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar)));
                    xpaVar2.i(ulVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        rec recVar = new rec(hl.M(14.0f), hl.M(14.0f), this.s);
                        this.s = recVar;
                        vsb.x(this, recVar, xrb.z9, trbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    xpaVar2.i(this.s);
                }
                xpaVar2.setRightDrawableTopPadding(-hl.M(0.5f));
                if (this.J == null) {
                    xpaVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = hl.v1(charSequence5, str8, trbVar);
                    }
                    i2 = 0;
                    xpaVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    xpaVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        xpaVar.l(xd6.M0(2131752919, r10), false);
                    } else {
                        i2 = 0;
                        xpaVar.l(xd6.M0(2131752920, r10), false);
                    }
                } else if (user.id == wec.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || ef7.s1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    xpaVar.setTextColor(this.S);
                    xpaVar.l(xd6.M0(2131747545, r10), false);
                } else {
                    xpaVar.setTextColor(this.R);
                    i2 = 0;
                    xpaVar.l(xd6.d0(i5, user, r10, r10), false);
                }
                imageView = this.d;
                if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(8);
                    imageView.setImageResource(i2);
                } else {
                    imageView.getVisibility();
                }
                this.P = fileLocation;
                if (user == null) {
                    de0Var.g(user, rb0Var);
                } else if (chat != null) {
                    de0Var.g(chat, rb0Var);
                } else {
                    de0Var.setImageDrawable(rb0Var);
                }
                de0Var.setRoundRadius(!this.W ? hl.M(12.777778f) : (chat == null || !chat.forum) ? hl.M(24.0f) : hl.M(14.0f));
                vsb.W(xpaVar2, xrb.G6, trbVar);
            }
        }
        xpaVar2.i(r10);
        xpaVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        de0Var.setRoundRadius(!this.W ? hl.M(12.777778f) : (chat == null || !chat.forum) ? hl.M(24.0f) : hl.M(14.0f));
        vsb.W(xpaVar2, xrb.G6, trbVar);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(68.0f) : 0), getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            yg2 yg2Var = this.e;
            if (yg2Var != null && yg2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(yg2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        xpa xpaVar = this.b;
        if (xpaVar != null) {
            CharSequence text = xpaVar.getText();
            if (!TextUtils.isEmpty(text)) {
                sb.append(text);
            }
        }
        TextView textView = this.n;
        if (textView != null && textView.getVisibility() == 0) {
            CharSequence text2 = textView.getText();
            if (!TextUtils.isEmpty(text2)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text2);
            }
        }
        xpa xpaVar2 = this.c;
        if (xpaVar2 != null) {
            CharSequence text3 = xpaVar2.getText();
            if (!TextUtils.isEmpty(text3)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text3);
            }
        }
        if (sb.length() > 0) {
            accessibilityNodeInfo.setContentDescription(sb);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAddButtonVisible(boolean z) {
        TextView textView = this.r;
        if (textView == null) {
            return;
        }
        textView.setVisibility(z ? 0 : 8);
    }

    public void setAvatarPadding(int i) {
        b(i, 0);
    }

    public void setCallCellStyle(int i) {
        this.a0 = true;
        xpa xpaVar = this.b;
        xpaVar.setTextSize(15);
        boolean z = xd6.a0;
        xpaVar.setLayoutParams(rwe.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        xpa xpaVar2 = this.c;
        xpaVar2.setTextSize(13);
        boolean z2 = xd6.a0;
        xpaVar2.setLayoutParams(rwe.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = hl.M(22.0f);
        mb0 mb0Var = this.a;
        mb0Var.setRoundRadius(M);
        boolean z3 = xd6.a0;
        mb0Var.setLayoutParams(rwe.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        yg2 yg2Var = this.e;
        if (yg2Var != null) {
            boolean z4 = xd6.a0;
            yg2Var.setLayoutParams(rwe.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
        }
    }

    public void setCheckDisabled(boolean z) {
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.setDisabled(z);
        }
    }

    public void setCloseIcon(View.OnClickListener onClickListener) {
        ImageView imageView = this.y;
        if (onClickListener == null) {
            if (imageView != null) {
                removeView(imageView);
                this.y = null;
                return;
            }
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = new ImageView(getContext());
            this.y = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER);
            c3f.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = xrb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            trb trbVar = this.E;
            vsb.s(imageView3, i, trbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = xrb.i6;
            vsb.R(imageView4, xrb.f0(xrb.v0(i2, trbVar), 5, -1), null, vsb.M(i2), trbVar);
            ImageView imageView5 = this.y;
            boolean z = xd6.a0;
            addView(imageView5, rwe.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
        }
        this.y.setOnClickListener(onClickListener);
    }

    public void setCurrentId(int i) {
        this.K = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.b.setTypeface(typeface);
    }

    public void setQuery(String str) {
        this.M = str;
        i(0);
    }

    public void setSelfAsSavedMessages(boolean z) {
        this.L = z;
    }

    @Override // qrb
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            trb trbVar = this.E;
            if (!this.b0) {
                this.R = xrb.v0(xrb.y6, trbVar);
                this.S = xrb.v0(xrb.Zl, trbVar);
            }
            xpa xpaVar = this.c;
            if (xpaVar != null) {
                int textColor = xpaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    xpaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    xpaVar.setTextColor(this.R);
                }
            }
            mb0 mb0Var = this.a;
            if (mb0Var != null) {
                mb0Var.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public tec(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
