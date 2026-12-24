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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ewc extends FrameLayout implements f38, e8c {
    public final h8c H;
    public final le0 I;
    public boolean J;
    public Object K;
    public CharSequence L;
    public CharSequence M;
    public int N;
    public boolean O;
    public String P;
    public String Q;
    public int R;
    public TLRPC.FileLocation S;
    public final int T;
    public int U;
    public int V;
    public boolean W;
    public final ge0 a;
    public final zb2 a0;
    public final p5b b;
    public long b0;
    public final p5b c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final fl2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final pn w;
    public final pn x;
    public ImageView y;

    public ewc(int i, int i2, h8c h8cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.T = hwc.w0;
        this.a0 = new zb2(this);
        this.H = h8cVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            rl4.w(textView, l8c.Bi, h8cVar, 1, 14.0f);
            textView.setBackground(d8c.f(l8c.xi, 14.0f));
            textView.setText(xo6.M0(2131754479, null));
            textView.setPadding(cn.M(17.0f), 0, cn.M(17.0f), 0);
            boolean z3 = xo6.a0;
            addView(textView, mgf.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((j19.e(textView, textView.getPaint()) + cn.M(48.0f)) / cn.p);
        } else {
            i3 = 0;
        }
        this.U = l8c.u0(l8c.s6, h8cVar);
        this.V = l8c.u0(l8c.Rl, h8cVar);
        this.I = new le0((h8c) null);
        ge0 ge0Var = new ge0((byte) 10, context, this);
        this.a = ge0Var;
        ge0Var.setRoundRadius(cn.M(24.0f));
        boolean z4 = xo6.a0;
        addView(ge0Var, mgf.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        n9c.W(p5bVar, l8c.A6, h8cVar);
        p5bVar.setTypeface(cn.o());
        p5bVar.setTextSize(16);
        p5bVar.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z5 = xo6.a0;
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
        addView(p5bVar, mgf.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new pn(cn.M(20.0f), p5bVar);
        this.x = new pn(cn.M(20.0f), p5bVar);
        p5b p5bVar2 = new p5b(context);
        this.c = p5bVar2;
        p5bVar2.setTextSize(15);
        p5bVar2.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z6 = xo6.a0;
        addView(p5bVar2, mgf.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = l8c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i7, h8cVar, mode);
        imageView.setVisibility(8);
        boolean z7 = xo6.a0;
        addView(imageView, mgf.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = xo6.a0;
            addView(checkBoxSquare, mgf.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.e = fl2Var;
            fl2Var.setDrawUnchecked(false);
            fl2Var.setDrawBackgroundAsArc(3);
            fl2Var.b(-1, l8c.X5, l8c.e7);
            boolean z9 = xo6.a0;
            addView(fl2Var, mgf.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            n9c.s(imageView2, l8c.xi, h8cVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = xo6.a0;
            addView(imageView2, mgf.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            anf.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            n9c.X(textView2, l8c.di, h8cVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = xo6.a0;
            addView(textView2, mgf.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? l8c.mi : z ? l8c.li : (z3 && TextUtils.isEmpty(str)) ? l8c.xi : l8c.Wd;
        h8c h8cVar = this.H;
        int u0 = l8c.u0(i, h8cVar);
        n9c.X(textView, i, h8cVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(cn.M(6.0f), cn.M(0.66f), cn.M(6.0f), cn.M(1.0f));
            textView.setTranslationX(cn.M(6.0f));
            ShapeDrawable Z = l8c.Z(cn.M(32.0f), l8c.q1(0.12f, u0));
            j9c K = n9c.K(0.12f, i);
            textView.setBackground(Z);
            n9c.j(textView, Z, K, null, h8cVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(xo6.M0(2131754375, null));
            textView.setPadding(cn.M(6.0f), cn.M(0.66f), cn.M(6.0f), cn.M(1.0f));
            textView.setTranslationX(cn.M(6.0f));
            l4a W = l8c.W(l8c.q1(0.12f, u0), cn.M(32.0f), cn.M(32.0f));
            j9c K2 = n9c.K(0.12f, i);
            textView.setBackground(W);
            n9c.j(textView, W, null, K2, h8cVar);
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

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.Rl));
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.mi));
        hashSet.add(Integer.valueOf(l8c.li));
        hashSet.add(Integer.valueOf(l8c.Wd));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        ge0 ge0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ge0Var.getLayoutParams();
        layoutParams.leftMargin = cn.M(xo6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = cn.M(xo6.a0 ? i + 7 : 0.0f);
        ge0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = xo6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = cn.M(i3);
        if (xo6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = cn.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = cn.M(xo6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = cn.M(xo6.a0 ? i + 64 + i2 : 28.0f);
        fl2 fl2Var = this.e;
        if (fl2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) fl2Var.getLayoutParams();
            layoutParams4.leftMargin = cn.M(xo6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = cn.M(xo6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        fl2 fl2Var = this.e;
        if (fl2Var != null) {
            if (fl2Var.getVisibility() != 0) {
                fl2Var.setVisibility(0);
            }
            fl2Var.a(z, z2);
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
        p5b p5bVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            p5bVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && p5bVar != null) {
            try {
                charSequence = u24.m(charSequence, p5bVar.getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
        }
        this.L = charSequence;
        this.J = !(obj instanceof String);
        this.K = obj;
        this.W = z;
        setWillNotDraw(!z);
        i(0);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            yx3.a(canvas, l8c.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(v58 v58Var, CharSequence charSequence, boolean z) {
        String M0;
        Object a2;
        boolean z2 = v58Var.e;
        int i = this.T;
        if (z2) {
            M0 = v58Var.c <= 0 ? v58Var.f ? xo6.M0(2131747602, null) : xo6.M0(2131747603, null) : xo6.M0(2131747607, null);
        } else {
            boolean z3 = v58Var.b;
            int i2 = v58Var.c;
            int i3 = v58Var.a;
            int i4 = 2131747418;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747463;
                } else if (z3) {
                    M0 = xo6.M0(2131747480, null);
                }
                M0 = xo6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? xo6.M0(2131747480, null) : xo6.M0(2131747418, null) : currentTime < 3600 ? xo6.a0("WillUnmuteIn", null, 2131742208, xo6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? xo6.a0("WillUnmuteIn", null, 2131742208, xo6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? xo6.a0("WillUnmuteIn", null, 2131742208, xo6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = xo6.M0(2131747456, null);
            }
            if (v58Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (km3.B(v58Var.d)) {
            TLRPC.EncryptedChat b1 = pq7.v1(i).b1(Integer.valueOf((int) (v58Var.d & 4294967295L)));
            if (b1 == null || (a2 = pq7.v1(i).a2(Long.valueOf(b1.user_id))) == null) {
                return;
            }
            d(a2, charSequence, M0, false);
            return;
        }
        if (km3.D(v58Var.d)) {
            Object a22 = pq7.v1(i).a2(Long.valueOf(v58Var.d));
            if (a22 != null) {
                d(a22, charSequence, M0, z);
                return;
            }
            return;
        }
        Object N0 = pq7.v1(i).N0(Long.valueOf(-v58Var.d));
        if (N0 != null) {
            d(N0, charSequence, M0, z);
        }
    }

    public final void g(int i, htc htcVar, boolean z) {
        CharSequence M0;
        long j = htcVar.y;
        if (j > 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            String p = uwc.p(a2);
            if (a2 != null) {
                d(a2, null, !TextUtils.isEmpty(p) ? y50.i("@", p) : a2.bot ? xo6.M0(2131753111, null) : a2.contact ? xo6.M0(2131750715, null) : xo6.M0(2131750642, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
        if (N0 != null) {
            if (N0.participants_count != 0) {
                boolean V = hh2.V(N0);
                int i2 = N0.participants_count;
                M0 = V ? xo6.H(',', "Subscribers", i2) : xo6.H(',', "Members", i2);
            } else {
                M0 = !hh2.t0(N0) ? (!hh2.T(N0) || N0.megagroup) ? xo6.M0(2131748277, null) : xo6.M0(2131752258, null) : (!hh2.T(N0) || N0.megagroup) ? xo6.M0(2131748274, null) : xo6.M0(2131752247, null);
            }
            d(N0, null, M0, z);
        }
    }

    public Object getCurrentObject() {
        return this.K;
    }

    public long getDialogId() {
        return this.b0;
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public final void h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i > 0) {
            i += cn.M(6.0f);
        }
        if (xo6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (xo6.a0) {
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
    public void i(int i) {
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        yg0 yg0Var;
        le0 le0Var;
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
        this.b0 = 0L;
        this.c0 = false;
        Object obj = this.K;
        if (obj instanceof TLRPC.User) {
            user = (TLRPC.User) obj;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation3 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            this.b0 = user.id;
            fileLocation = fileLocation3;
            chat = null;
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat2 = (TLRPC.Chat) obj;
            TLRPC.ChatPhoto chatPhoto = chat2.photo;
            TLRPC.FileLocation fileLocation4 = chatPhoto != null ? chatPhoto.photo_small : null;
            this.b0 = chat2.id;
            this.c0 = hh2.Y(chat2);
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
            int i3 = pq7.A5;
            boolean z5 = (i & 2) != 0 && ((fileLocation2 = this.S) == null ? fileLocation != null : !(fileLocation != null && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id));
            if (user != null && !z5 && (i & 4) != 0) {
                TLRPC.UserStatus userStatus2 = user.status;
                if ((userStatus2 != null ? userStatus2.expires : 0) != this.R) {
                    z5 = true;
                }
            }
            if (z5 || this.L != null || this.Q == null || (i & 1) == 0) {
                str3 = null;
                z4 = z5;
            } else {
                if (user != null) {
                    str3 = cn.G2(cn.E2(uwc.r(user)));
                } else {
                    str3 = cn.G2(cn.E2(chat == null ? "" : chat.title));
                }
                z4 = z5;
                if (!str3.equals(this.Q)) {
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
        boolean z6 = this.K instanceof String;
        yg0 yg0Var2 = this.a;
        p5b p5bVar = this.c;
        p5b p5bVar2 = this.b;
        le0 le0Var2 = this.I;
        if (z6) {
            ((FrameLayout.LayoutParams) p5bVar2.getLayoutParams()).topMargin = cn.M(19.0f);
            String str5 = (String) this.K;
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
                    le0Var2.f(11);
                    break;
                case 1:
                    le0Var2.f(6);
                    break;
                case 2:
                    le0Var2.f(5);
                    break;
                case 3:
                    le0Var2.f(4);
                    break;
                case 4:
                    le0Var2.f(24);
                    break;
                case 5:
                    le0Var2.f(8);
                    break;
                case 6:
                    le0Var2.f(10);
                    break;
                case 7:
                    le0Var2.f(9);
                    break;
                case '\b':
                    le0Var2.f(23);
                    break;
                case '\t':
                    le0Var2.f(7);
                    break;
            }
            yg0Var2.p(null, "50_50", le0Var2);
            this.M = "";
            le0Var = le0Var2;
            yg0Var = yg0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) p5bVar2.getLayoutParams()).topMargin = cn.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    le0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.L;
                    int i4 = this.N;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        yg0Var = yg0Var2;
                        le0Var = le0Var2;
                        le0Var.j(j, charSequence2, null, null);
                    } else {
                        yg0Var = yg0Var2;
                        long j2 = i4;
                        le0Var = le0Var2;
                        le0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.O && uwc.D(user)) {
                    p5bVar2.l(xo6.M0(2131745460, null), true);
                    p5bVar.l(null, false);
                    le0Var2.f(1);
                    yg0Var2.m(null, "50_50", le0Var2, user);
                    ((FrameLayout.LayoutParams) p5bVar2.getLayoutParams()).topMargin = cn.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                le0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.R = userStatus3.expires;
                } else {
                    this.R = 0;
                }
            }
            le0Var = le0Var2;
            yg0Var = yg0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.L;
        h8c h8cVar = this.H;
        if (charSequence3 != null) {
            this.Q = r10;
            String str6 = this.P;
            if (str6 != null) {
                charSequence3 = cn.y1(charSequence3, str6, h8cVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = u24.m(charSequence3, p5bVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                p5bVar2.l(charSequence3, z3);
            }
            z3 = false;
            p5bVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? uwc.r(user) : cn.G2(cn.E2(str));
                this.Q = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String G2 = cn.G2(cn.E2(str));
                this.Q = G2;
                str2 = G2;
            } else {
                this.Q = "";
                str2 = str4;
            }
            String str7 = this.P;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = cn.y1(str2, str7, h8cVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = u24.m(charSequence4, p5bVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                p5bVar2.l(charSequence4, z2);
            }
            z2 = false;
            p5bVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? km3.c(user) : chat != null ? km3.c(chat) : 0L;
        pn pnVar = this.w;
        if (c3 == 0) {
            pnVar.g(r10, false);
            p5bVar2.setLeftDrawable((Drawable) r10);
        } else {
            pnVar.j(c3, false);
            pnVar.k(Integer.valueOf(l8c.u0(l8c.t9, h8cVar)));
            p5bVar2.setLeftDrawable(pnVar);
        }
        int i5 = this.T;
        if (user != null) {
            pq7.v1(i5);
            if (pq7.I2(user) && !pq7.v1(i5).R3()) {
                if (km3.f(user.emoji_status) != 0) {
                    long f = km3.f(user.emoji_status);
                    pn pnVar2 = this.x;
                    pnVar2.j(f, false);
                    pnVar2.k(Integer.valueOf(l8c.u0(l8c.t9, h8cVar)));
                    p5bVar2.i(pnVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        cwc cwcVar = new cwc(cn.M(14.0f), cn.M(14.0f), this.s);
                        this.s = cwcVar;
                        n9c.x(this, cwcVar, l8c.t9, h8cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    p5bVar2.i(this.s);
                }
                p5bVar2.setRightDrawableTopPadding(-cn.M(0.5f));
                if (this.M == null) {
                    p5bVar.setTextColor(this.U);
                    CharSequence charSequence5 = this.M;
                    String str8 = this.P;
                    if (str8 != null) {
                        charSequence5 = cn.y1(charSequence5, str8, h8cVar);
                    }
                    i2 = 0;
                    p5bVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    p5bVar.setTextColor(this.U);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        p5bVar.l(xo6.M0(2131752889, r10), false);
                    } else {
                        i2 = 0;
                        p5bVar.l(xo6.M0(2131752890, r10), false);
                    }
                } else if (user.id == hwc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || pq7.v1(i5).f0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    p5bVar.setTextColor(this.V);
                    p5bVar.l(xo6.M0(2131747388, r10), false);
                } else {
                    p5bVar.setTextColor(this.U);
                    i2 = 0;
                    p5bVar.l(xo6.d0(i5, user, r10, r10), false);
                }
                imageView = this.d;
                if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(8);
                    imageView.setImageResource(i2);
                } else {
                    imageView.getVisibility();
                }
                this.S = fileLocation;
                if (user == null) {
                    yg0Var.g(user, le0Var);
                } else if (chat != null) {
                    yg0Var.g(chat, le0Var);
                } else {
                    yg0Var.setImageDrawable(le0Var);
                }
                yg0Var.setRoundRadius(!this.c0 ? cn.M(12.777778f) : (chat == null || !chat.forum) ? cn.M(24.0f) : cn.M(14.0f));
                n9c.W(p5bVar2, l8c.A6, h8cVar);
            }
        }
        p5bVar2.i(r10);
        p5bVar2.setRightDrawableTopPadding(0);
        if (this.M == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.S = fileLocation;
        if (user == null) {
        }
        yg0Var.setRoundRadius(!this.c0 ? cn.M(12.777778f) : (chat == null || !chat.forum) ? cn.M(24.0f) : cn.M(14.0f));
        n9c.W(p5bVar2, l8c.A6, h8cVar);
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
        j38.e().b(this, j38.r4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(68.0f) : 0), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            fl2 fl2Var = this.e;
            if (fl2Var != null && fl2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(fl2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        p5b p5bVar = this.b;
        if (p5bVar != null) {
            CharSequence text = p5bVar.getText();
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
        p5b p5bVar2 = this.c;
        if (p5bVar2 != null) {
            CharSequence text3 = p5bVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(this.d0 ? 56.0f : 58.0f) + (this.W ? 1 : 0), TLObject.FLAG_30));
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
        this.d0 = true;
        p5b p5bVar = this.b;
        p5bVar.setTextSize(15);
        boolean z = xo6.a0;
        p5bVar.setLayoutParams(mgf.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        p5b p5bVar2 = this.c;
        p5bVar2.setTextSize(13);
        boolean z2 = xo6.a0;
        p5bVar2.setLayoutParams(mgf.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = cn.M(22.0f);
        ge0 ge0Var = this.a;
        ge0Var.setRoundRadius(M);
        boolean z3 = xo6.a0;
        ge0Var.setLayoutParams(mgf.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        fl2 fl2Var = this.e;
        if (fl2Var != null) {
            boolean z4 = xo6.a0;
            fl2Var.setLayoutParams(mgf.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            anf.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = l8c.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            h8c h8cVar = this.H;
            n9c.s(imageView3, i, h8cVar, mode);
            ImageView imageView4 = this.y;
            int i2 = l8c.c6;
            n9c.R(imageView4, l8c.d0(l8c.u0(i2, h8cVar), 5, -1), null, n9c.M(i2), h8cVar);
            ImageView imageView5 = this.y;
            boolean z = xo6.a0;
            addView(imageView5, mgf.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
        }
        this.y.setOnClickListener(onClickListener);
    }

    public void setCurrentId(int i) {
        this.N = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.b.setTypeface(typeface);
    }

    public void setQuery(String str) {
        this.P = str;
        i(0);
    }

    public void setSelfAsSavedMessages(boolean z) {
        this.O = z;
    }

    @Override // e8c
    public final void updateColors() {
        try {
            int i = this.U;
            int i2 = this.V;
            h8c h8cVar = this.H;
            if (!this.e0) {
                this.U = l8c.u0(l8c.s6, h8cVar);
                this.V = l8c.u0(l8c.Rl, h8cVar);
            }
            p5b p5bVar = this.c;
            if (p5bVar != null) {
                int textColor = p5bVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    p5bVar.setTextColor(this.V);
                } else if (textColor == i) {
                    p5bVar.setTextColor(this.U);
                }
            }
            ge0 ge0Var = this.a;
            if (ge0Var != null) {
                ge0Var.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public ewc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
