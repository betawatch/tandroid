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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class ugc extends FrameLayout implements zr7, otb {
    public final rtb E;
    public final oc0 F;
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
    public final o92 U;
    public long V;
    public boolean W;
    public final jc0 a;
    public boolean a0;
    public final tra b;
    public boolean b0;
    public final tra c;
    public final ImageView d;
    public final di2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final bm w;
    public final bm x;
    public ImageView y;

    public ugc(int i, int i2, rtb rtbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = xgc.t0;
        this.U = new o92(this);
        this.E = rtbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            ig4.w(textView, wtb.Ji, rtbVar, 1, 14.0f);
            textView.setBackground(ntb.f(wtb.Fi, 14.0f));
            textView.setText(of6.M0(2131754479, null));
            textView.setPadding(ol.M(17.0f), 0, ol.M(17.0f), 0);
            boolean z3 = of6.a0;
            addView(textView, sye.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + ol.M(48.0f)) / ol.p);
        } else {
            i3 = 0;
        }
        this.R = wtb.v0(wtb.y6, rtbVar);
        this.S = wtb.v0(wtb.Zl, rtbVar);
        this.F = new oc0((rtb) null);
        jc0 jc0Var = new jc0((byte) 10, context, this);
        this.a = jc0Var;
        jc0Var.setRoundRadius(ol.M(24.0f));
        boolean z4 = of6.a0;
        addView(jc0Var, sye.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        tra traVar = new tra(context);
        this.b = traVar;
        uub.W(traVar, wtb.G6, rtbVar);
        traVar.setTypeface(ol.o());
        traVar.setTextSize(16);
        traVar.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z5 = of6.a0;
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
        addView(traVar, sye.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new bm(ol.M(20.0f), traVar);
        this.x = new bm(ol.M(20.0f), traVar);
        tra traVar2 = new tra(context);
        this.c = traVar2;
        traVar2.setTextSize(15);
        traVar2.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z6 = of6.a0;
        addView(traVar2, sye.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = wtb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i7, rtbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = of6.a0;
        addView(imageView, sye.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = of6.a0;
            addView(checkBoxSquare, sye.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            di2 di2Var = new di2(21, rtbVar, context);
            this.e = di2Var;
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            di2Var.b(-1, wtb.d6, wtb.k7);
            boolean z9 = of6.a0;
            addView(di2Var, sye.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            uub.s(imageView2, wtb.Fi, rtbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = of6.a0;
            addView(imageView2, sye.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            d5f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            uub.X(textView2, wtb.li, rtbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = of6.a0;
            addView(textView2, sye.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? wtb.ui : z ? wtb.ti : (z3 && TextUtils.isEmpty(str)) ? wtb.Fi : wtb.ce;
        rtb rtbVar = this.E;
        int v0 = wtb.v0(i, rtbVar);
        uub.X(textView, i, rtbVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(ol.M(6.0f), ol.M(0.66f), ol.M(6.0f), ol.M(1.0f));
            textView.setTranslationX(ol.M(6.0f));
            ShapeDrawable b0 = wtb.b0(ol.M(32.0f), wtb.p1(0.12f, v0));
            qub K = uub.K(0.12f, i);
            textView.setBackground(b0);
            uub.j(textView, b0, K, null, rtbVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(of6.M0(2131754375, null));
            textView.setPadding(ol.M(6.0f), ol.M(0.66f), ol.M(6.0f), ol.M(1.0f));
            textView.setTranslationX(ol.M(6.0f));
            eg0 Y = wtb.Y(wtb.p1(0.12f, v0), ol.M(32.0f), ol.M(32.0f));
            qub K2 = uub.K(0.12f, i);
            textView.setBackground(Y);
            uub.j(textView, Y, null, K2, rtbVar);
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

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.Zl));
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.ui));
        hashSet.add(Integer.valueOf(wtb.ti));
        hashSet.add(Integer.valueOf(wtb.ce));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        jc0 jc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jc0Var.getLayoutParams();
        layoutParams.leftMargin = ol.M(of6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = ol.M(of6.a0 ? i + 7 : 0.0f);
        jc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = of6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = ol.M(i3);
        if (of6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = ol.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = ol.M(of6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = ol.M(of6.a0 ? i + 64 + i2 : 28.0f);
        di2 di2Var = this.e;
        if (di2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) di2Var.getLayoutParams();
            layoutParams4.leftMargin = ol.M(of6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = ol.M(of6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.e;
        if (di2Var != null) {
            if (di2Var.getVisibility() != 0) {
                di2Var.setVisibility(0);
            }
            di2Var.a(z, z2);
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
        tra traVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            traVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && traVar != null) {
            try {
                charSequence = sx3.m(charSequence, traVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.l4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            ct3.a(canvas, wtb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(su7 su7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = su7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = su7Var.c <= 0 ? su7Var.f ? of6.M0(2131747754, null) : of6.M0(2131747755, null) : of6.M0(2131747759, null);
        } else {
            boolean z3 = su7Var.b;
            int i2 = su7Var.c;
            int i3 = su7Var.a;
            int i4 = 2131747570;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747615;
                } else if (z3) {
                    M0 = of6.M0(2131747632, null);
                }
                M0 = of6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? of6.M0(2131747632, null) : of6.M0(2131747570, null) : currentTime < 3600 ? of6.a0("WillUnmuteIn", null, 2131742409, of6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? of6.a0("WillUnmuteIn", null, 2131742409, of6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? of6.a0("WillUnmuteIn", null, 2131742409, of6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = of6.M0(2131747608, null);
            }
            if (su7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (uh3.B(su7Var.d)) {
            TLRPC.EncryptedChat a1 = yg7.s1(i).a1(Integer.valueOf((int) (su7Var.d & 4294967295L)));
            if (a1 == null || (X1 = yg7.s1(i).X1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(X1, charSequence, M0, false);
            return;
        }
        if (uh3.D(su7Var.d)) {
            Object X12 = yg7.s1(i).X1(Long.valueOf(su7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = yg7.s1(i).M0(Long.valueOf(-su7Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, bec becVar, boolean z) {
        CharSequence M0;
        long j = becVar.y;
        if (j > 0) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
            String p = lhc.p(X1);
            if (X1 != null) {
                d(X1, null, !TextUtils.isEmpty(p) ? z00.i("@", p) : X1.bot ? of6.M0(2131753141, null) : X1.contact ? of6.M0(2131750749, null) : of6.M0(2131750676, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = yg7.s1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = ne2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? of6.H(',', "Subscribers", i2) : of6.H(',', "Members", i2);
            } else {
                M0 = !ne2.t0(M02) ? (!ne2.T(M02) || M02.megagroup) ? of6.M0(2131748384, null) : of6.M0(2131752291, null) : (!ne2.T(M02) || M02.megagroup) ? of6.M0(2131748381, null) : of6.M0(2131752280, null);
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
            i += ol.M(6.0f);
        }
        if (of6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (of6.a0) {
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
        af0 af0Var;
        oc0 oc0Var;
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
            this.W = ne2.Y(chat2);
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
            int i3 = yg7.s5;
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
                    str3 = ol.D2(ol.B2(lhc.r(user)));
                } else {
                    str3 = ol.D2(ol.B2(chat == null ? "" : chat.title));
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
        af0 af0Var2 = this.a;
        tra traVar = this.c;
        tra traVar2 = this.b;
        oc0 oc0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) traVar2.getLayoutParams()).topMargin = ol.M(19.0f);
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
                    oc0Var2.f(11);
                    break;
                case 1:
                    oc0Var2.f(6);
                    break;
                case 2:
                    oc0Var2.f(5);
                    break;
                case 3:
                    oc0Var2.f(4);
                    break;
                case 4:
                    oc0Var2.f(24);
                    break;
                case 5:
                    oc0Var2.f(8);
                    break;
                case 6:
                    oc0Var2.f(10);
                    break;
                case 7:
                    oc0Var2.f(9);
                    break;
                case '\b':
                    oc0Var2.f(23);
                    break;
                case '\t':
                    oc0Var2.f(7);
                    break;
            }
            af0Var2.p(null, "50_50", oc0Var2);
            this.J = "";
            oc0Var = oc0Var2;
            af0Var = af0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) traVar2.getLayoutParams()).topMargin = ol.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    oc0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.I;
                    int i4 = this.K;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        af0Var = af0Var2;
                        oc0Var = oc0Var2;
                        oc0Var.j(j, charSequence2, null, null);
                    } else {
                        af0Var = af0Var2;
                        long j2 = i4;
                        oc0Var = oc0Var2;
                        oc0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.L && lhc.D(user)) {
                    traVar2.l(of6.M0(2131745616, null), true);
                    traVar.l(null, false);
                    oc0Var2.f(1);
                    af0Var2.n(null, "50_50", oc0Var2, user);
                    ((FrameLayout.LayoutParams) traVar2.getLayoutParams()).topMargin = ol.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                oc0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.O = userStatus3.expires;
                } else {
                    this.O = 0;
                }
            }
            oc0Var = oc0Var2;
            af0Var = af0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.I;
        rtb rtbVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = ol.v1(charSequence3, str6, rtbVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = sx3.m(charSequence3, traVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                traVar2.l(charSequence3, z3);
            }
            z3 = false;
            traVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? lhc.r(user) : ol.D2(ol.B2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String D2 = ol.D2(ol.B2(str));
                this.N = D2;
                str2 = D2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = ol.v1(str2, str7, rtbVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = sx3.m(charSequence4, traVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                traVar2.l(charSequence4, z2);
            }
            z2 = false;
            traVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? uh3.c(user) : chat != null ? uh3.c(chat) : 0L;
        bm bmVar = this.w;
        if (c3 == 0) {
            bmVar.g(r10, false);
            traVar2.setLeftDrawable((Drawable) r10);
        } else {
            bmVar.j(c3, false);
            bmVar.k(Integer.valueOf(wtb.v0(wtb.z9, rtbVar)));
            traVar2.setLeftDrawable(bmVar);
        }
        int i5 = this.Q;
        if (user != null) {
            yg7.s1(i5);
            if (yg7.E2(user) && !yg7.s1(i5).L3()) {
                if (uh3.f(user.emoji_status) != 0) {
                    long f = uh3.f(user.emoji_status);
                    bm bmVar2 = this.x;
                    bmVar2.j(f, false);
                    bmVar2.k(Integer.valueOf(wtb.v0(wtb.z9, rtbVar)));
                    traVar2.i(bmVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        sgc sgcVar = new sgc(ol.M(14.0f), ol.M(14.0f), this.s);
                        this.s = sgcVar;
                        uub.x(this, sgcVar, wtb.z9, rtbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    traVar2.i(this.s);
                }
                traVar2.setRightDrawableTopPadding(-ol.M(0.5f));
                if (this.J == null) {
                    traVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = ol.v1(charSequence5, str8, rtbVar);
                    }
                    i2 = 0;
                    traVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    traVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        traVar.l(of6.M0(2131752919, r10), false);
                    } else {
                        i2 = 0;
                        traVar.l(of6.M0(2131752920, r10), false);
                    }
                } else if (user.id == xgc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || yg7.s1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    traVar.setTextColor(this.S);
                    traVar.l(of6.M0(2131747540, r10), false);
                } else {
                    traVar.setTextColor(this.R);
                    i2 = 0;
                    traVar.l(of6.d0(i5, user, r10, r10), false);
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
                    af0Var.g(user, oc0Var);
                } else if (chat != null) {
                    af0Var.g(chat, oc0Var);
                } else {
                    af0Var.setImageDrawable(oc0Var);
                }
                af0Var.setRoundRadius(!this.W ? ol.M(12.777778f) : (chat == null || !chat.forum) ? ol.M(24.0f) : ol.M(14.0f));
                uub.W(traVar2, wtb.G6, rtbVar);
            }
        }
        traVar2.i(r10);
        traVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        af0Var.setRoundRadius(!this.W ? ol.M(12.777778f) : (chat == null || !chat.forum) ? ol.M(24.0f) : ol.M(14.0f));
        uub.W(traVar2, wtb.G6, rtbVar);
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
        ds7.e().b(this, ds7.l4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.e().n(this, ds7.l4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(68.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            di2 di2Var = this.e;
            if (di2Var != null && di2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(di2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        tra traVar = this.b;
        if (traVar != null) {
            CharSequence text = traVar.getText();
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
        tra traVar2 = this.c;
        if (traVar2 != null) {
            CharSequence text3 = traVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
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
        tra traVar = this.b;
        traVar.setTextSize(15);
        boolean z = of6.a0;
        traVar.setLayoutParams(sye.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        tra traVar2 = this.c;
        traVar2.setTextSize(13);
        boolean z2 = of6.a0;
        traVar2.setLayoutParams(sye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = ol.M(22.0f);
        jc0 jc0Var = this.a;
        jc0Var.setRoundRadius(M);
        boolean z3 = of6.a0;
        jc0Var.setLayoutParams(sye.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        di2 di2Var = this.e;
        if (di2Var != null) {
            boolean z4 = of6.a0;
            di2Var.setLayoutParams(sye.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            d5f.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = wtb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            rtb rtbVar = this.E;
            uub.s(imageView3, i, rtbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = wtb.i6;
            uub.R(imageView4, wtb.f0(wtb.v0(i2, rtbVar), 5, -1), null, uub.M(i2), rtbVar);
            ImageView imageView5 = this.y;
            boolean z = of6.a0;
            addView(imageView5, sye.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // otb
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            rtb rtbVar = this.E;
            if (!this.b0) {
                this.R = wtb.v0(wtb.y6, rtbVar);
                this.S = wtb.v0(wtb.Zl, rtbVar);
            }
            tra traVar = this.c;
            if (traVar != null) {
                int textColor = traVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    traVar.setTextColor(this.S);
                } else if (textColor == i) {
                    traVar.setTextColor(this.R);
                }
            }
            jc0 jc0Var = this.a;
            if (jc0Var != null) {
                jc0Var.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public ugc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
