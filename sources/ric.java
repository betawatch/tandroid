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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ric extends FrameLayout implements ut7, kvb {
    public final nvb E;
    public final uc0 F;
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
    public final t92 U;
    public long V;
    public boolean W;
    public final pc0 a;
    public boolean a0;
    public final tta b;
    public boolean b0;
    public final tta c;
    public final ImageView d;
    public final ii2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final hm w;
    public final hm x;
    public ImageView y;

    public ric(int i, int i2, nvb nvbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = uic.t0;
        this.U = new t92(this);
        this.E = nvbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            xg4.w(textView, svb.Hi, nvbVar, 1, 14.0f);
            textView.setBackground(jvb.f(svb.Di, 14.0f));
            textView.setText(fg6.M0(2131754479, null));
            textView.setPadding(ul.M(17.0f), 0, ul.M(17.0f), 0);
            boolean z3 = fg6.a0;
            addView(textView, n0f.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + ul.M(48.0f)) / ul.p);
        } else {
            i3 = 0;
        }
        this.R = svb.w0(svb.y6, nvbVar);
        this.S = svb.w0(svb.Xl, nvbVar);
        this.F = new uc0((nvb) null);
        pc0 pc0Var = new pc0((byte) 10, context, this);
        this.a = pc0Var;
        pc0Var.setRoundRadius(ul.M(24.0f));
        boolean z4 = fg6.a0;
        addView(pc0Var, n0f.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        qwb.W(ttaVar, svb.G6, nvbVar);
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(16);
        ttaVar.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z5 = fg6.a0;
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
        addView(ttaVar, n0f.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new hm(ul.M(20.0f), ttaVar);
        this.x = new hm(ul.M(20.0f), ttaVar);
        tta ttaVar2 = new tta(context);
        this.c = ttaVar2;
        ttaVar2.setTextSize(15);
        ttaVar2.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z6 = fg6.a0;
        addView(ttaVar2, n0f.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = svb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView, i7, nvbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = fg6.a0;
        addView(imageView, n0f.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = fg6.a0;
            addView(checkBoxSquare, n0f.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.e = ii2Var;
            ii2Var.setDrawUnchecked(false);
            ii2Var.setDrawBackgroundAsArc(3);
            ii2Var.b(-1, svb.d6, svb.k7);
            boolean z9 = fg6.a0;
            addView(ii2Var, n0f.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            qwb.s(imageView2, svb.Di, nvbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = fg6.a0;
            addView(imageView2, n0f.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            b7f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            qwb.X(textView2, svb.ji, nvbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = fg6.a0;
            addView(textView2, n0f.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? svb.si : z ? svb.ri : (z3 && TextUtils.isEmpty(str)) ? svb.Di : svb.ce;
        nvb nvbVar = this.E;
        int w0 = svb.w0(i, nvbVar);
        qwb.X(textView, i, nvbVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(ul.M(6.0f), ul.M(0.66f), ul.M(6.0f), ul.M(1.0f));
            textView.setTranslationX(ul.M(6.0f));
            ShapeDrawable b0 = svb.b0(ul.M(32.0f), svb.r1(0.12f, w0));
            mwb K = qwb.K(0.12f, i);
            textView.setBackground(b0);
            qwb.j(textView, b0, K, null, nvbVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(fg6.M0(2131754375, null));
            textView.setPadding(ul.M(6.0f), ul.M(0.66f), ul.M(6.0f), ul.M(1.0f));
            textView.setTranslationX(ul.M(6.0f));
            kg0 Y = svb.Y(svb.r1(0.12f, w0), ul.M(32.0f), ul.M(32.0f));
            mwb K2 = qwb.K(0.12f, i);
            textView.setBackground(Y);
            qwb.j(textView, Y, null, K2, nvbVar);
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

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.Xl));
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.k7));
        hashSet.add(Integer.valueOf(svb.si));
        hashSet.add(Integer.valueOf(svb.ri));
        hashSet.add(Integer.valueOf(svb.ce));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        pc0 pc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pc0Var.getLayoutParams();
        layoutParams.leftMargin = ul.M(fg6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = ul.M(fg6.a0 ? i + 7 : 0.0f);
        pc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = fg6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = ul.M(i3);
        if (fg6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = ul.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = ul.M(fg6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = ul.M(fg6.a0 ? i + 64 + i2 : 28.0f);
        ii2 ii2Var = this.e;
        if (ii2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ii2Var.getLayoutParams();
            layoutParams4.leftMargin = ul.M(fg6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = ul.M(fg6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        ii2 ii2Var = this.e;
        if (ii2Var != null) {
            if (ii2Var.getVisibility() != 0) {
                ii2Var.setVisibility(0);
            }
            ii2Var.a(z, z2);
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
        tta ttaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            ttaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && ttaVar != null) {
            try {
                charSequence = yx3.m(charSequence, ttaVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            it3.a(canvas, svb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(kw7 kw7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = kw7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = kw7Var.c <= 0 ? kw7Var.f ? fg6.M0(2131747715, null) : fg6.M0(2131747716, null) : fg6.M0(2131747720, null);
        } else {
            boolean z3 = kw7Var.b;
            int i2 = kw7Var.c;
            int i3 = kw7Var.a;
            int i4 = 2131747531;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747576;
                } else if (z3) {
                    M0 = fg6.M0(2131747593, null);
                }
                M0 = fg6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? fg6.M0(2131747593, null) : fg6.M0(2131747531, null) : currentTime < 3600 ? fg6.a0("WillUnmuteIn", null, 2131742365, fg6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? fg6.a0("WillUnmuteIn", null, 2131742365, fg6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? fg6.a0("WillUnmuteIn", null, 2131742365, fg6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = fg6.M0(2131747569, null);
            }
            if (kw7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (ai3.B(kw7Var.d)) {
            TLRPC.EncryptedChat a1 = qh7.s1(i).a1(Integer.valueOf((int) (kw7Var.d & 4294967295L)));
            if (a1 == null || (X1 = qh7.s1(i).X1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(X1, charSequence, M0, false);
            return;
        }
        if (ai3.D(kw7Var.d)) {
            Object X12 = qh7.s1(i).X1(Long.valueOf(kw7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = qh7.s1(i).M0(Long.valueOf(-kw7Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, yfc yfcVar, boolean z) {
        CharSequence M0;
        long j = yfcVar.y;
        if (j > 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
            String p = ijc.p(X1);
            if (X1 != null) {
                d(X1, null, !TextUtils.isEmpty(p) ? f10.i("@", p) : X1.bot ? fg6.M0(2131753142, null) : X1.contact ? fg6.M0(2131750750, null) : fg6.M0(2131750677, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = se2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? fg6.H(',', "Subscribers", i2) : fg6.H(',', "Members", i2);
            } else {
                M0 = !se2.t0(M02) ? (!se2.T(M02) || M02.megagroup) ? fg6.M0(2131748385, null) : fg6.M0(2131752292, null) : (!se2.T(M02) || M02.megagroup) ? fg6.M0(2131748382, null) : fg6.M0(2131752281, null);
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
            i += ul.M(6.0f);
        }
        if (fg6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (fg6.a0) {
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
        gf0 gf0Var;
        uc0 uc0Var;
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
            this.W = se2.Y(chat2);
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
            int i3 = qh7.w5;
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
                    str3 = ul.E2(ul.C2(ijc.r(user)));
                } else {
                    str3 = ul.E2(ul.C2(chat == null ? "" : chat.title));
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
        gf0 gf0Var2 = this.a;
        tta ttaVar = this.c;
        tta ttaVar2 = this.b;
        uc0 uc0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) ttaVar2.getLayoutParams()).topMargin = ul.M(19.0f);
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
                    uc0Var2.f(11);
                    break;
                case 1:
                    uc0Var2.f(6);
                    break;
                case 2:
                    uc0Var2.f(5);
                    break;
                case 3:
                    uc0Var2.f(4);
                    break;
                case 4:
                    uc0Var2.f(24);
                    break;
                case 5:
                    uc0Var2.f(8);
                    break;
                case 6:
                    uc0Var2.f(10);
                    break;
                case 7:
                    uc0Var2.f(9);
                    break;
                case '\b':
                    uc0Var2.f(23);
                    break;
                case '\t':
                    uc0Var2.f(7);
                    break;
            }
            gf0Var2.p(null, "50_50", uc0Var2);
            this.J = "";
            uc0Var = uc0Var2;
            gf0Var = gf0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) ttaVar2.getLayoutParams()).topMargin = ul.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    uc0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.I;
                    int i4 = this.K;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        gf0Var = gf0Var2;
                        uc0Var = uc0Var2;
                        uc0Var.j(j, charSequence2, null, null);
                    } else {
                        gf0Var = gf0Var2;
                        long j2 = i4;
                        uc0Var = uc0Var2;
                        uc0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.L && ijc.D(user)) {
                    ttaVar2.l(fg6.M0(2131745574, null), true);
                    ttaVar.l(null, false);
                    uc0Var2.f(1);
                    gf0Var2.n(null, "50_50", uc0Var2, user);
                    ((FrameLayout.LayoutParams) ttaVar2.getLayoutParams()).topMargin = ul.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                uc0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.O = userStatus3.expires;
                } else {
                    this.O = 0;
                }
            }
            uc0Var = uc0Var2;
            gf0Var = gf0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.I;
        nvb nvbVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = ul.w1(charSequence3, str6, nvbVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = yx3.m(charSequence3, ttaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                ttaVar2.l(charSequence3, z3);
            }
            z3 = false;
            ttaVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? ijc.r(user) : ul.E2(ul.C2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String E2 = ul.E2(ul.C2(str));
                this.N = E2;
                str2 = E2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = ul.w1(str2, str7, nvbVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = yx3.m(charSequence4, ttaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                ttaVar2.l(charSequence4, z2);
            }
            z2 = false;
            ttaVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? ai3.c(user) : chat != null ? ai3.c(chat) : 0L;
        hm hmVar = this.w;
        if (c3 == 0) {
            hmVar.g(r10, false);
            ttaVar2.setLeftDrawable((Drawable) r10);
        } else {
            hmVar.j(c3, false);
            hmVar.k(Integer.valueOf(svb.w0(svb.z9, nvbVar)));
            ttaVar2.setLeftDrawable(hmVar);
        }
        int i5 = this.Q;
        if (user != null) {
            qh7.s1(i5);
            if (qh7.F2(user) && !qh7.s1(i5).N3()) {
                if (ai3.f(user.emoji_status) != 0) {
                    long f = ai3.f(user.emoji_status);
                    hm hmVar2 = this.x;
                    hmVar2.j(f, false);
                    hmVar2.k(Integer.valueOf(svb.w0(svb.z9, nvbVar)));
                    ttaVar2.i(hmVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        pic picVar = new pic(ul.M(14.0f), ul.M(14.0f), this.s);
                        this.s = picVar;
                        qwb.x(this, picVar, svb.z9, nvbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    ttaVar2.i(this.s);
                }
                ttaVar2.setRightDrawableTopPadding(-ul.M(0.5f));
                if (this.J == null) {
                    ttaVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = ul.w1(charSequence5, str8, nvbVar);
                    }
                    i2 = 0;
                    ttaVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    ttaVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        ttaVar.l(fg6.M0(2131752920, r10), false);
                    } else {
                        i2 = 0;
                        ttaVar.l(fg6.M0(2131752921, r10), false);
                    }
                } else if (user.id == uic.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || qh7.s1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    ttaVar.setTextColor(this.S);
                    ttaVar.l(fg6.M0(2131747501, r10), false);
                } else {
                    ttaVar.setTextColor(this.R);
                    i2 = 0;
                    ttaVar.l(fg6.d0(i5, user, r10, r10), false);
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
                    gf0Var.g(user, uc0Var);
                } else if (chat != null) {
                    gf0Var.g(chat, uc0Var);
                } else {
                    gf0Var.setImageDrawable(uc0Var);
                }
                gf0Var.setRoundRadius(!this.W ? ul.M(12.777778f) : (chat == null || !chat.forum) ? ul.M(24.0f) : ul.M(14.0f));
                qwb.W(ttaVar2, svb.G6, nvbVar);
            }
        }
        ttaVar2.i(r10);
        ttaVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        gf0Var.setRoundRadius(!this.W ? ul.M(12.777778f) : (chat == null || !chat.forum) ? ul.M(24.0f) : ul.M(14.0f));
        qwb.W(ttaVar2, svb.G6, nvbVar);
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
        yt7.e().b(this, yt7.n4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(68.0f) : 0), getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            ii2 ii2Var = this.e;
            if (ii2Var != null && ii2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(ii2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        tta ttaVar = this.b;
        if (ttaVar != null) {
            CharSequence text = ttaVar.getText();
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
        tta ttaVar2 = this.c;
        if (ttaVar2 != null) {
            CharSequence text3 = ttaVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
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
        tta ttaVar = this.b;
        ttaVar.setTextSize(15);
        boolean z = fg6.a0;
        ttaVar.setLayoutParams(n0f.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        tta ttaVar2 = this.c;
        ttaVar2.setTextSize(13);
        boolean z2 = fg6.a0;
        ttaVar2.setLayoutParams(n0f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = ul.M(22.0f);
        pc0 pc0Var = this.a;
        pc0Var.setRoundRadius(M);
        boolean z3 = fg6.a0;
        pc0Var.setLayoutParams(n0f.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        ii2 ii2Var = this.e;
        if (ii2Var != null) {
            boolean z4 = fg6.a0;
            ii2Var.setLayoutParams(n0f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            b7f.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = svb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            nvb nvbVar = this.E;
            qwb.s(imageView3, i, nvbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = svb.i6;
            qwb.R(imageView4, svb.f0(svb.w0(i2, nvbVar), 5, -1), null, qwb.M(i2), nvbVar);
            ImageView imageView5 = this.y;
            boolean z = fg6.a0;
            addView(imageView5, n0f.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // kvb
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            nvb nvbVar = this.E;
            if (!this.b0) {
                this.R = svb.w0(svb.y6, nvbVar);
                this.S = svb.w0(svb.Xl, nvbVar);
            }
            tta ttaVar = this.c;
            if (ttaVar != null) {
                int textColor = ttaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    ttaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    ttaVar.setTextColor(this.R);
                }
            }
            pc0 pc0Var = this.a;
            if (pc0Var != null) {
                pc0Var.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public ric(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
