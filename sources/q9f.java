// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class q9f extends FrameLayout implements ax7, rle {
    public final ule H;
    public final sd0 I;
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
    public final od0 a;
    public final r92 a0;
    public final bwa b;
    public long b0;
    public final bwa c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final ki2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final an w;
    public final an x;
    public ImageView y;

    public q9f(int i, int i2, ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.T = t9f.w0;
        this.a0 = new r92((ViewGroup) this, (byte) 3);
        this.H = uleVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            sh4.w(textView, yle.Bi, uleVar, 1, 14.0f);
            textView.setBackground(qle.f(yle.xi, 14.0f));
            textView.setText(fj6.M0(2131754479, null));
            textView.setPadding(nm.M(17.0f), 0, nm.M(17.0f), 0);
            boolean z3 = fj6.a0;
            addView(textView, euh.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((nu8.e(textView, textView.getPaint()) + nm.M(48.0f)) / nm.p);
        } else {
            i3 = 0;
        }
        this.U = yle.u0(yle.s6, uleVar);
        this.V = yle.u0(yle.Rl, uleVar);
        this.I = new sd0((ule) null);
        od0 od0Var = new od0((byte) 10, context, this);
        this.a = od0Var;
        od0Var.setRoundRadius(nm.M(24.0f));
        boolean z4 = fj6.a0;
        addView(od0Var, euh.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        ane.W(bwaVar, yle.A6, uleVar);
        bwaVar.setTypeface(nm.o());
        bwaVar.setTextSize(16);
        bwaVar.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z5 = fj6.a0;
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
        addView(bwaVar, euh.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new an(nm.M(20.0f), bwaVar);
        this.x = new an(nm.M(20.0f), bwaVar);
        bwa bwaVar2 = new bwa(context);
        this.c = bwaVar2;
        bwaVar2.setTextSize(15);
        bwaVar2.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z6 = fj6.a0;
        addView(bwaVar2, euh.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = yle.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i7, uleVar, mode);
        imageView.setVisibility(8);
        boolean z7 = fj6.a0;
        addView(imageView, euh.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = fj6.a0;
            addView(checkBoxSquare, euh.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.e = ki2Var;
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(3);
            ki2Var.b(-1, yle.X5, yle.e7);
            boolean z9 = fj6.a0;
            addView(ki2Var, euh.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            ane.s(imageView2, yle.xi, uleVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = fj6.a0;
            addView(imageView2, euh.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            u0i.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            ane.X(textView2, yle.di, uleVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = fj6.a0;
            addView(textView2, euh.d(-2, -2.0f, (z11 ? (byte) 3 : (byte) 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? yle.mi : z ? yle.li : (z3 && TextUtils.isEmpty(str)) ? yle.xi : yle.Wd;
        ule uleVar = this.H;
        int u0 = yle.u0(i, uleVar);
        ane.X(textView, i, uleVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(nm.M(6.0f), nm.M(0.66f), nm.M(6.0f), nm.M(1.0f));
            textView.setTranslationX(nm.M(6.0f));
            ShapeDrawable Z = yle.Z(nm.M(32.0f), yle.q1(0.12f, u0));
            wme K = ane.K(0.12f, i);
            textView.setBackground(Z);
            ane.j(textView, Z, K, null, uleVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(fj6.M0(2131754375, null));
            textView.setPadding(nm.M(6.0f), nm.M(0.66f), nm.M(6.0f), nm.M(1.0f));
            textView.setTranslationX(nm.M(6.0f));
            qw9 W = yle.W(yle.q1(0.12f, u0), nm.M(32.0f), nm.M(32.0f));
            wme K2 = ane.K(0.12f, i);
            textView.setBackground(W);
            ane.j(textView, W, null, K2, uleVar);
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

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.Rl));
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.e7));
        hashSet.add(Integer.valueOf(yle.mi));
        hashSet.add(Integer.valueOf(yle.li));
        hashSet.add(Integer.valueOf(yle.Wd));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        od0 od0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) od0Var.getLayoutParams();
        layoutParams.leftMargin = nm.M(fj6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = nm.M(fj6.a0 ? i + 7 : 0.0f);
        od0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = fj6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = nm.M(i3);
        if (fj6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = nm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = nm.M(fj6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = nm.M(fj6.a0 ? i + 64 + i2 : 28.0f);
        ki2 ki2Var = this.e;
        if (ki2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ki2Var.getLayoutParams();
            layoutParams4.leftMargin = nm.M(fj6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = nm.M(fj6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.e;
        if (ki2Var != null) {
            if (ki2Var.getVisibility() != 0) {
                ki2Var.setVisibility(0);
            }
            ki2Var.a(z, z2);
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

    public final void d(k2d k2dVar, boolean z) {
        e(k2dVar, null, null, z);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            su3.a(canvas, yle.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        bwa bwaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            bwaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && bwaVar != null) {
            try {
                charSequence = oz3.m(charSequence, bwaVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    public final void f(qz7 qz7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object b2;
        boolean z2 = qz7Var.e;
        int i = this.T;
        if (z2) {
            M0 = qz7Var.c <= 0 ? qz7Var.f ? fj6.M0(2131747572, null) : fj6.M0(2131747573, null) : fj6.M0(2131747577, null);
        } else {
            boolean z3 = qz7Var.b;
            int i2 = qz7Var.c;
            int i3 = qz7Var.a;
            int i4 = 2131747388;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747433;
                } else if (z3) {
                    M0 = fj6.M0(2131747450, null);
                }
                M0 = fj6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? fj6.M0(2131747450, null) : fj6.M0(2131747388, null) : currentTime < 3600 ? fj6.a0("WillUnmuteIn", null, 2131742176, fj6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? fj6.a0("WillUnmuteIn", null, 2131742176, fj6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? fj6.a0("WillUnmuteIn", null, 2131742176, fj6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = fj6.M0(2131747426, null);
            }
            if (qz7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (gj3.B(qz7Var.d)) {
            TLRPC.EncryptedChat c1 = mk7.w1(i).c1(Integer.valueOf((int) (qz7Var.d & 4294967295L)));
            if (c1 == null || (b2 = mk7.w1(i).b2(Long.valueOf(c1.user_id))) == null) {
                return;
            }
            e(b2, charSequence, M0, false);
            return;
        }
        if (gj3.D(qz7Var.d)) {
            Object b22 = mk7.w1(i).b2(Long.valueOf(qz7Var.d));
            if (b22 != null) {
                e(b22, charSequence, M0, z);
                return;
            }
            return;
        }
        Object O0 = mk7.w1(i).O0(Long.valueOf(-qz7Var.d));
        if (O0 != null) {
            e(O0, charSequence, M0, z);
        }
    }

    public final void g(int i, v6f v6fVar, boolean z) {
        CharSequence M0;
        long j = v6fVar.y;
        if (j > 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            String p = faf.p(b2);
            if (b2 != null) {
                e(b2, null, !TextUtils.isEmpty(p) ? h50.i("@", p) : b2.bot ? fj6.M0(2131753111, null) : b2.contact ? fj6.M0(2131750715, null) : fj6.M0(2131750642, null), z);
                return;
            }
            return;
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (O0.participants_count != 0) {
                boolean V = qe2.V(O0);
                int i2 = O0.participants_count;
                M0 = V ? fj6.H(',', "Subscribers", i2) : fj6.H(',', "Members", i2);
            } else {
                M0 = !qe2.t0(O0) ? (!qe2.T(O0) || O0.megagroup) ? fj6.M0(2131748247, null) : fj6.M0(2131752258, null) : (!qe2.T(O0) || O0.megagroup) ? fj6.M0(2131748244, null) : fj6.M0(2131752247, null);
            }
            e(O0, null, M0, z);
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
            i += nm.M(6.0f);
        }
        if (fj6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (fj6.a0) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0350  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.graphics.drawable.Drawable, boolean[], int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(int i) {
        k2d k2dVar;
        bxb bxbVar;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        sd0 sd0Var;
        boolean z;
        String str2;
        boolean z2;
        float f;
        int i2;
        h3d h3dVar;
        TextView textView;
        ImageView imageView;
        boolean z3;
        String str3;
        boolean z4;
        TLRPC.FileLocation fileLocation2;
        this.b0 = 0L;
        this.c0 = false;
        Object obj = this.K;
        if (obj instanceof k2d) {
            k2dVar = (k2d) obj;
            TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
            TLRPC.FileLocation fileLocation3 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            this.b0 = k2dVar.id;
            fileLocation = fileLocation3;
            bxbVar = null;
        } else if (obj instanceof bxb) {
            bxb bxbVar2 = (bxb) obj;
            TLRPC.ChatPhoto chatPhoto = bxbVar2.photo;
            TLRPC.FileLocation fileLocation4 = chatPhoto != null ? chatPhoto.photo_small : null;
            this.b0 = bxbVar2.id;
            this.c0 = qe2.Y(bxbVar2);
            fileLocation = fileLocation4;
            bxbVar = bxbVar2;
            k2dVar = null;
        } else {
            k2dVar = null;
            bxbVar = null;
            fileLocation = null;
        }
        String str4 = "";
        if (i != 0) {
            int i3 = mk7.A5;
            boolean z5 = (i & 2) != 0 && ((fileLocation2 = this.S) == null ? fileLocation != null : !(fileLocation != null && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id));
            if (k2dVar != null && !z5 && (i & 4) != 0) {
                h3d h3dVar2 = k2dVar.status;
                if ((h3dVar2 != null ? h3dVar2.expires : 0) != this.R) {
                    z5 = true;
                }
            }
            if (z5 || this.L != null || this.Q == null || (i & 1) == 0) {
                str3 = null;
                z4 = z5;
            } else {
                if (k2dVar != null) {
                    str3 = nm.G2(nm.E2(faf.r(k2dVar)));
                } else {
                    str3 = nm.G2(nm.E2(bxbVar == null ? "" : bxbVar.title));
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
        od0 od0Var = this.a;
        bwa bwaVar = this.c;
        bwa bwaVar2 = this.b;
        sd0 sd0Var2 = this.I;
        if (z6) {
            ((FrameLayout.LayoutParams) bwaVar2.getLayoutParams()).topMargin = nm.M(19.0f);
            String str5 = (String) this.K;
            str5.getClass();
            switch (str5) {
                case "archived":
                    sd0Var2.f(11);
                    break;
                case "groups":
                    sd0Var2.f(6);
                    break;
                case "non_contacts":
                    sd0Var2.f(5);
                    break;
                case "contacts":
                    sd0Var2.f(4);
                    break;
                case "new_chats":
                    sd0Var2.f(24);
                    break;
                case "bots":
                    sd0Var2.f(8);
                    break;
                case "read":
                    sd0Var2.f(10);
                    break;
                case "muted":
                    sd0Var2.f(9);
                    break;
                case "existing_chats":
                    sd0Var2.f(23);
                    break;
                case "channels":
                    sd0Var2.f(7);
                    break;
            }
            od0Var.p(null, "50_50", sd0Var2);
            this.M = "";
            sd0Var = sd0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) bwaVar2.getLayoutParams()).topMargin = nm.M(10.0f);
            if (k2dVar == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (bxbVar != null) {
                    sd0Var2.o(bxbVar);
                } else {
                    CharSequence charSequence = this.L;
                    int i4 = this.N;
                    if (charSequence != null) {
                        String charSequence2 = charSequence.toString();
                        sd0Var = sd0Var2;
                        sd0Var.j(i4, charSequence2, null, null);
                    } else {
                        sd0Var = sd0Var2;
                        sd0Var.j(i4, "#", null, null);
                    }
                }
            } else {
                if (this.O && faf.D(k2dVar)) {
                    bwaVar2.l(fj6.M0(2131745430, null), true);
                    bwaVar.l(null, false);
                    sd0Var2.f(1);
                    od0Var.m(null, "50_50", sd0Var2, k2dVar);
                    ((FrameLayout.LayoutParams) bwaVar2.getLayoutParams()).topMargin = nm.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                sd0Var2.p(k2dVar);
                h3d h3dVar3 = k2dVar.status;
                if (h3dVar3 != null) {
                    this.R = h3dVar3.expires;
                } else {
                    this.R = 0;
                }
            }
            sd0Var = sd0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.L;
        ule uleVar = this.H;
        if (charSequence3 != null) {
            this.Q = r10;
            String str6 = this.P;
            if (str6 != null) {
                charSequence3 = nm.y1(charSequence3, str6, uleVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = oz3.m(charSequence3, bwaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                bwaVar2.l(charSequence3, z3);
            }
            z3 = false;
            bwaVar2.l(charSequence3, z3);
        } else {
            if (k2dVar != null) {
                String r = str == null ? faf.r(k2dVar) : nm.G2(nm.E2(str));
                this.Q = r;
                str2 = r;
            } else if (bxbVar != null) {
                if (str == null) {
                    str = bxbVar.title;
                }
                String G2 = nm.G2(nm.E2(str));
                this.Q = G2;
                str2 = G2;
            } else {
                this.Q = "";
                str2 = str4;
            }
            String str7 = this.P;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = nm.y1(str2, str7, uleVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = oz3.m(charSequence4, bwaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                bwaVar2.l(charSequence4, z2);
            }
            z2 = false;
            bwaVar2.l(charSequence4, z2);
        }
        long c = k2dVar != null ? gj3.c(k2dVar) : bxbVar != null ? gj3.c(bxbVar) : 0L;
        an anVar = this.w;
        if (c == 0) {
            anVar.g(r10, false);
            bwaVar2.setLeftDrawable((Drawable) r10);
        } else {
            anVar.j(c, false);
            anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
            bwaVar2.setLeftDrawable(anVar);
        }
        int i5 = this.T;
        if (k2dVar != null) {
            mk7.w1(i5);
            if (mk7.J2(k2dVar) && !mk7.w1(i5).R3()) {
                if (gj3.f(k2dVar.emoji_status) != 0) {
                    long f2 = gj3.f(k2dVar.emoji_status);
                    an anVar2 = this.x;
                    f = 14.0f;
                    anVar2.j(f2, false);
                    anVar2.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
                    bwaVar2.i(anVar2);
                } else {
                    f = 14.0f;
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        sj3 sj3Var = new sj3(this.s, nm.M(14.0f), nm.M(14.0f), (byte) 2);
                        this.s = sj3Var;
                        ane.x(this, sj3Var, yle.t9, uleVar, PorterDuff.Mode.MULTIPLY);
                    }
                    bwaVar2.i(this.s);
                }
                bwaVar2.setRightDrawableTopPadding(-nm.M(0.5f));
                if (this.M == null) {
                    bwaVar.setTextColor(this.U);
                    CharSequence charSequence5 = this.M;
                    String str8 = this.P;
                    if (str8 != null) {
                        charSequence5 = nm.y1(charSequence5, str8, uleVar);
                    }
                    i2 = 0;
                    bwaVar.l(charSequence5, false);
                } else if (k2dVar == null) {
                    i2 = 0;
                } else if (k2dVar.bot) {
                    bwaVar.setTextColor(this.U);
                    if (k2dVar.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        bwaVar.l(fj6.M0(2131752889, r10), false);
                    } else {
                        i2 = 0;
                        bwaVar.l(fj6.M0(2131752890, r10), false);
                    }
                } else if (k2dVar.id == t9f.h(i5).e() || (((h3dVar = k2dVar.status) != null && h3dVar.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || mk7.w1(i5).f0.containsKey(Long.valueOf(k2dVar.id)))) {
                    i2 = 0;
                    bwaVar.setTextColor(this.V);
                    bwaVar.l(fj6.M0(2131747358, r10), false);
                } else {
                    bwaVar.setTextColor(this.U);
                    i2 = 0;
                    bwaVar.l(fj6.d0(i5, k2dVar, r10, r10), false);
                }
                imageView = this.d;
                if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(8);
                    imageView.setImageResource(i2);
                } else {
                    imageView.getVisibility();
                }
                this.S = fileLocation;
                if (k2dVar == null) {
                    od0Var.g(k2dVar, sd0Var);
                } else if (bxbVar != null) {
                    od0Var.g(bxbVar, sd0Var);
                } else {
                    od0Var.setImageDrawable(sd0Var);
                }
                od0Var.setRoundRadius(!this.c0 ? nm.M(12.777778f) : (bxbVar == null || !bxbVar.forum) ? nm.M(24.0f) : nm.M(f));
                ane.W(bwaVar2, yle.A6, uleVar);
            }
        }
        f = 14.0f;
        bwaVar2.i(r10);
        bwaVar2.setRightDrawableTopPadding(0);
        if (this.M == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.S = fileLocation;
        if (k2dVar == null) {
        }
        od0Var.setRoundRadius(!this.c0 ? nm.M(12.777778f) : (bxbVar == null || !bxbVar.forum) ? nm.M(24.0f) : nm.M(f));
        ane.W(bwaVar2, yle.A6, uleVar);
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
        ex7.e().b(this, ex7.r4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(68.0f) : 0), getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            ki2 ki2Var = this.e;
            if (ki2Var != null && ki2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(ki2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        bwa bwaVar = this.b;
        if (bwaVar != null) {
            CharSequence text = bwaVar.getText();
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
        bwa bwaVar2 = this.c;
        if (bwaVar2 != null) {
            CharSequence text3 = bwaVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(this.d0 ? 56.0f : 58.0f) + (this.W ? 1 : 0), TLObject.FLAG_30));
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
        bwa bwaVar = this.b;
        bwaVar.setTextSize(15);
        boolean z = fj6.a0;
        bwaVar.setLayoutParams(euh.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        bwa bwaVar2 = this.c;
        bwaVar2.setTextSize(13);
        boolean z2 = fj6.a0;
        bwaVar2.setLayoutParams(euh.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = nm.M(22.0f);
        od0 od0Var = this.a;
        od0Var.setRoundRadius(M);
        boolean z3 = fj6.a0;
        od0Var.setLayoutParams(euh.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        ki2 ki2Var = this.e;
        if (ki2Var != null) {
            boolean z4 = fj6.a0;
            ki2Var.setLayoutParams(euh.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            u0i.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = yle.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ule uleVar = this.H;
            ane.s(imageView3, i, uleVar, mode);
            ImageView imageView4 = this.y;
            int i2 = yle.c6;
            ane.R(imageView4, yle.d0(yle.u0(i2, uleVar), 5, -1), null, ane.M(i2), uleVar);
            ImageView imageView5 = this.y;
            boolean z = fj6.a0;
            addView(imageView5, euh.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // rle
    public final void updateColors() {
        try {
            int i = this.U;
            int i2 = this.V;
            ule uleVar = this.H;
            if (!this.e0) {
                this.U = yle.u0(yle.s6, uleVar);
                this.V = yle.u0(yle.Rl, uleVar);
            }
            bwa bwaVar = this.c;
            if (bwaVar != null) {
                int textColor = bwaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    bwaVar.setTextColor(this.V);
                } else if (textColor == i) {
                    bwaVar.setTextColor(this.U);
                }
            }
            od0 od0Var = this.a;
            if (od0Var != null) {
                od0Var.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public q9f(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
