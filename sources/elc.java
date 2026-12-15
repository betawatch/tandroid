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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class elc extends FrameLayout implements qv7, zxb {
    public final cyb E;
    public final ad0 F;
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
    public final v92 U;
    public long V;
    public boolean W;
    public final vc0 a;
    public boolean a0;
    public final yva b;
    public boolean b0;
    public final yva c;
    public final ImageView d;
    public final yi2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final om w;
    public final om x;
    public ImageView y;

    public elc(int i, int i2, cyb cybVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = ilc.t0;
        this.U = new v92(this);
        this.E = cybVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            zu2.s(textView, gyb.Bi, cybVar, 1, 14.0f);
            textView.setBackground(yxb.f(gyb.xi, 14.0f));
            textView.setText(ki6.M0(2131754479, null));
            textView.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
            boolean z3 = ki6.a0;
            addView(textView, l3f.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + bm.M(48.0f)) / bm.p);
        } else {
            i3 = 0;
        }
        this.R = gyb.u0(gyb.s6, cybVar);
        this.S = gyb.u0(gyb.Rl, cybVar);
        this.F = new ad0((cyb) null);
        vc0 vc0Var = new vc0((byte) 10, context, this);
        this.a = vc0Var;
        vc0Var.setRoundRadius(bm.M(24.0f));
        boolean z4 = ki6.a0;
        addView(vc0Var, l3f.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        yva yvaVar = new yva(context);
        this.b = yvaVar;
        izb.W(yvaVar, gyb.A6, cybVar);
        yvaVar.setTypeface(bm.o());
        yvaVar.setTextSize(16);
        yvaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z5 = ki6.a0;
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
        addView(yvaVar, l3f.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new om(bm.M(20.0f), yvaVar);
        this.x = new om(bm.M(20.0f), yvaVar);
        yva yvaVar2 = new yva(context);
        this.c = yvaVar2;
        yvaVar2.setTextSize(15);
        yvaVar2.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z6 = ki6.a0;
        addView(yvaVar2, l3f.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = gyb.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.s(imageView, i7, cybVar, mode);
        imageView.setVisibility(8);
        boolean z7 = ki6.a0;
        addView(imageView, l3f.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = ki6.a0;
            addView(checkBoxSquare, l3f.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            yi2 yi2Var = new yi2(21, cybVar, context);
            this.e = yi2Var;
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            yi2Var.b(-1, gyb.X5, gyb.e7);
            boolean z9 = ki6.a0;
            addView(yi2Var, l3f.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            izb.s(imageView2, gyb.xi, cybVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = ki6.a0;
            addView(imageView2, l3f.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            v9f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            izb.X(textView2, gyb.di, cybVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = ki6.a0;
            addView(textView2, l3f.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? gyb.mi : z ? gyb.li : (z3 && TextUtils.isEmpty(str)) ? gyb.xi : gyb.Wd;
        cyb cybVar = this.E;
        int u0 = gyb.u0(i, cybVar);
        izb.X(textView, i, cybVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(bm.M(6.0f), bm.M(0.66f), bm.M(6.0f), bm.M(1.0f));
            textView.setTranslationX(bm.M(6.0f));
            ShapeDrawable Y = gyb.Y(bm.M(32.0f), gyb.p1(0.12f, u0));
            ezb K = izb.K(0.12f, i);
            textView.setBackground(Y);
            izb.j(textView, Y, K, null, cybVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(ki6.M0(2131754375, null));
            textView.setPadding(bm.M(6.0f), bm.M(0.66f), bm.M(6.0f), bm.M(1.0f));
            textView.setTranslationX(bm.M(6.0f));
            zv9 V = gyb.V(gyb.p1(0.12f, u0), bm.M(32.0f), bm.M(32.0f));
            ezb K2 = izb.K(0.12f, i);
            textView.setBackground(V);
            izb.j(textView, V, null, K2, cybVar);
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

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.Rl));
        hashSet.add(Integer.valueOf(gyb.X5));
        hashSet.add(Integer.valueOf(gyb.e7));
        hashSet.add(Integer.valueOf(gyb.mi));
        hashSet.add(Integer.valueOf(gyb.li));
        hashSet.add(Integer.valueOf(gyb.Wd));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        vc0 vc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vc0Var.getLayoutParams();
        layoutParams.leftMargin = bm.M(ki6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = bm.M(ki6.a0 ? i + 7 : 0.0f);
        vc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = ki6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = bm.M(i3);
        if (ki6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = bm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = bm.M(ki6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = bm.M(ki6.a0 ? i + 64 + i2 : 28.0f);
        yi2 yi2Var = this.e;
        if (yi2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) yi2Var.getLayoutParams();
            layoutParams4.leftMargin = bm.M(ki6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = bm.M(ki6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.e;
        if (yi2Var != null) {
            if (yi2Var.getVisibility() != 0) {
                yi2Var.setVisibility(0);
            }
            yi2Var.a(z, z2);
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
        yva yvaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            yvaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && yvaVar != null) {
            try {
                charSequence = ry3.m(charSequence, yvaVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.n4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            bu3.a(canvas, gyb.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(fy7 fy7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = fy7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = fy7Var.c <= 0 ? fy7Var.f ? ki6.M0(2131747682, null) : ki6.M0(2131747683, null) : ki6.M0(2131747687, null);
        } else {
            boolean z3 = fy7Var.b;
            int i2 = fy7Var.c;
            int i3 = fy7Var.a;
            int i4 = 2131747498;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747543;
                } else if (z3) {
                    M0 = ki6.M0(2131747560, null);
                }
                M0 = ki6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? ki6.M0(2131747560, null) : ki6.M0(2131747498, null) : currentTime < 3600 ? ki6.a0("WillUnmuteIn", null, 2131742322, ki6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? ki6.a0("WillUnmuteIn", null, 2131742322, ki6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? ki6.a0("WillUnmuteIn", null, 2131742322, ki6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = ki6.M0(2131747536, null);
            }
            if (fy7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (si3.B(fy7Var.d)) {
            TLRPC.EncryptedChat a1 = oj7.s1(i).a1(Integer.valueOf((int) (fy7Var.d & 4294967295L)));
            if (a1 == null || (X1 = oj7.s1(i).X1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(X1, charSequence, M0, false);
            return;
        }
        if (si3.D(fy7Var.d)) {
            Object X12 = oj7.s1(i).X1(Long.valueOf(fy7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = oj7.s1(i).M0(Long.valueOf(-fy7Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, kic kicVar, boolean z) {
        CharSequence M0;
        long j = kicVar.y;
        if (j > 0) {
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j));
            String p = wlc.p(X1);
            if (X1 != null) {
                d(X1, null, !TextUtils.isEmpty(p) ? o40.j("@", p) : X1.bot ? ki6.M0(2131753143, null) : X1.contact ? ki6.M0(2131750751, null) : ki6.M0(2131750678, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = oj7.s1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = bf2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? ki6.H(',', "Subscribers", i2) : ki6.H(',', "Members", i2);
            } else {
                M0 = !bf2.t0(M02) ? (!bf2.T(M02) || M02.megagroup) ? ki6.M0(2131748359, null) : ki6.M0(2131752293, null) : (!bf2.T(M02) || M02.megagroup) ? ki6.M0(2131748356, null) : ki6.M0(2131752282, null);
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
            i += bm.M(6.0f);
        }
        if (ki6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (ki6.a0) {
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
        mf0 mf0Var;
        ad0 ad0Var;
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
            this.W = bf2.Y(chat2);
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
            int i3 = oj7.w5;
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
                    str3 = bm.F2(bm.D2(wlc.r(user)));
                } else {
                    str3 = bm.F2(bm.D2(chat == null ? "" : chat.title));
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
        mf0 mf0Var2 = this.a;
        yva yvaVar = this.c;
        yva yvaVar2 = this.b;
        ad0 ad0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) yvaVar2.getLayoutParams()).topMargin = bm.M(19.0f);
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
                    ad0Var2.f(11);
                    break;
                case 1:
                    ad0Var2.f(6);
                    break;
                case 2:
                    ad0Var2.f(5);
                    break;
                case 3:
                    ad0Var2.f(4);
                    break;
                case 4:
                    ad0Var2.f(24);
                    break;
                case 5:
                    ad0Var2.f(8);
                    break;
                case 6:
                    ad0Var2.f(10);
                    break;
                case 7:
                    ad0Var2.f(9);
                    break;
                case '\b':
                    ad0Var2.f(23);
                    break;
                case '\t':
                    ad0Var2.f(7);
                    break;
            }
            mf0Var2.p(null, "50_50", ad0Var2);
            this.J = "";
            ad0Var = ad0Var2;
            mf0Var = mf0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) yvaVar2.getLayoutParams()).topMargin = bm.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    ad0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.I;
                    int i4 = this.K;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        mf0Var = mf0Var2;
                        ad0Var = ad0Var2;
                        ad0Var.j(j, charSequence2, null, null);
                    } else {
                        mf0Var = mf0Var2;
                        long j2 = i4;
                        ad0Var = ad0Var2;
                        ad0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.L && wlc.D(user)) {
                    yvaVar2.l(ki6.M0(2131745541, null), true);
                    yvaVar.l(null, false);
                    ad0Var2.f(1);
                    mf0Var2.n(null, "50_50", ad0Var2, user);
                    ((FrameLayout.LayoutParams) yvaVar2.getLayoutParams()).topMargin = bm.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                ad0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.O = userStatus3.expires;
                } else {
                    this.O = 0;
                }
            }
            ad0Var = ad0Var2;
            mf0Var = mf0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.I;
        cyb cybVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = bm.x1(charSequence3, str6, cybVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = ry3.m(charSequence3, yvaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                yvaVar2.l(charSequence3, z3);
            }
            z3 = false;
            yvaVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? wlc.r(user) : bm.F2(bm.D2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String F2 = bm.F2(bm.D2(str));
                this.N = F2;
                str2 = F2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = bm.x1(str2, str7, cybVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = ry3.m(charSequence4, yvaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                yvaVar2.l(charSequence4, z2);
            }
            z2 = false;
            yvaVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? si3.c(user) : chat != null ? si3.c(chat) : 0L;
        om omVar = this.w;
        if (c3 == 0) {
            omVar.g(r10, false);
            yvaVar2.setLeftDrawable((Drawable) r10);
        } else {
            omVar.j(c3, false);
            omVar.k(Integer.valueOf(gyb.u0(gyb.t9, cybVar)));
            yvaVar2.setLeftDrawable(omVar);
        }
        int i5 = this.Q;
        if (user != null) {
            oj7.s1(i5);
            if (oj7.F2(user) && !oj7.s1(i5).N3()) {
                if (si3.f(user.emoji_status) != 0) {
                    long f = si3.f(user.emoji_status);
                    om omVar2 = this.x;
                    omVar2.j(f, false);
                    omVar2.k(Integer.valueOf(gyb.u0(gyb.t9, cybVar)));
                    yvaVar2.i(omVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        clc clcVar = new clc(bm.M(14.0f), bm.M(14.0f), this.s);
                        this.s = clcVar;
                        izb.x(this, clcVar, gyb.t9, cybVar, PorterDuff.Mode.MULTIPLY);
                    }
                    yvaVar2.i(this.s);
                }
                yvaVar2.setRightDrawableTopPadding(-bm.M(0.5f));
                if (this.J == null) {
                    yvaVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = bm.x1(charSequence5, str8, cybVar);
                    }
                    i2 = 0;
                    yvaVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    yvaVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        yvaVar.l(ki6.M0(2131752921, r10), false);
                    } else {
                        i2 = 0;
                        yvaVar.l(ki6.M0(2131752922, r10), false);
                    }
                } else if (user.id == ilc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || oj7.s1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    yvaVar.setTextColor(this.S);
                    yvaVar.l(ki6.M0(2131747468, r10), false);
                } else {
                    yvaVar.setTextColor(this.R);
                    i2 = 0;
                    yvaVar.l(ki6.d0(i5, user, r10, r10), false);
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
                    mf0Var.g(user, ad0Var);
                } else if (chat != null) {
                    mf0Var.g(chat, ad0Var);
                } else {
                    mf0Var.setImageDrawable(ad0Var);
                }
                mf0Var.setRoundRadius(!this.W ? bm.M(12.777778f) : (chat == null || !chat.forum) ? bm.M(24.0f) : bm.M(14.0f));
                izb.W(yvaVar2, gyb.A6, cybVar);
            }
        }
        yvaVar2.i(r10);
        yvaVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        mf0Var.setRoundRadius(!this.W ? bm.M(12.777778f) : (chat == null || !chat.forum) ? bm.M(24.0f) : bm.M(14.0f));
        izb.W(yvaVar2, gyb.A6, cybVar);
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
        uv7.e().b(this, uv7.n4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.e().n(this, uv7.n4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(ki6.a0 ? 0.0f : bm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(68.0f) : 0), getMeasuredHeight() - 1, gyb.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            yi2 yi2Var = this.e;
            if (yi2Var != null && yi2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(yi2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        yva yvaVar = this.b;
        if (yvaVar != null) {
            CharSequence text = yvaVar.getText();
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
        yva yvaVar2 = this.c;
        if (yvaVar2 != null) {
            CharSequence text3 = yvaVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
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
        yva yvaVar = this.b;
        yvaVar.setTextSize(15);
        boolean z = ki6.a0;
        yvaVar.setLayoutParams(l3f.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        yva yvaVar2 = this.c;
        yvaVar2.setTextSize(13);
        boolean z2 = ki6.a0;
        yvaVar2.setLayoutParams(l3f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = bm.M(22.0f);
        vc0 vc0Var = this.a;
        vc0Var.setRoundRadius(M);
        boolean z3 = ki6.a0;
        vc0Var.setLayoutParams(l3f.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        yi2 yi2Var = this.e;
        if (yi2Var != null) {
            boolean z4 = ki6.a0;
            yi2Var.setLayoutParams(l3f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            v9f.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = gyb.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            cyb cybVar = this.E;
            izb.s(imageView3, i, cybVar, mode);
            ImageView imageView4 = this.y;
            int i2 = gyb.c6;
            izb.R(imageView4, gyb.c0(gyb.u0(i2, cybVar), 5, -1), null, izb.M(i2), cybVar);
            ImageView imageView5 = this.y;
            boolean z = ki6.a0;
            addView(imageView5, l3f.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // zxb
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            cyb cybVar = this.E;
            if (!this.b0) {
                this.R = gyb.u0(gyb.s6, cybVar);
                this.S = gyb.u0(gyb.Rl, cybVar);
            }
            yva yvaVar = this.c;
            if (yvaVar != null) {
                int textColor = yvaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    yvaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    yvaVar.setTextColor(this.R);
                }
            }
            vc0 vc0Var = this.a;
            if (vc0Var != null) {
                vc0Var.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public elc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
