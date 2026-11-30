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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class mdc extends FrameLayout implements ap7, hqb {
    public final kqb E;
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
    public final g82 U;
    public long V;
    public boolean W;
    public final mb0 a;
    public boolean a0;
    public final qoa b;
    public boolean b0;
    public final qoa c;
    public final ImageView d;
    public final xg2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final tl w;
    public final tl x;
    public ImageView y;

    public mdc(int i, int i2, kqb kqbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = pdc.t0;
        this.U = new g82(this);
        this.E = kqbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            me4.w(textView, pqb.Ji, kqbVar, 1, 14.0f);
            textView.setBackground(gqb.f(pqb.Fi, 14.0f));
            textView.setText(sc6.M0(2131754479, null));
            textView.setPadding(gl.M(17.0f), 0, gl.M(17.0f), 0);
            boolean z3 = sc6.a0;
            addView(textView, que.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + gl.M(48.0f)) / gl.p);
        } else {
            i3 = 0;
        }
        this.R = pqb.v0(pqb.y6, kqbVar);
        this.S = pqb.v0(pqb.Zl, kqbVar);
        this.F = new rb0((kqb) null);
        mb0 mb0Var = new mb0((byte) 10, context, this);
        this.a = mb0Var;
        mb0Var.setRoundRadius(gl.M(24.0f));
        boolean z4 = sc6.a0;
        addView(mb0Var, que.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        nrb.W(qoaVar, pqb.G6, kqbVar);
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(16);
        qoaVar.setGravity((sc6.a0 ? 5 : 3) | 48);
        boolean z5 = sc6.a0;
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
        addView(qoaVar, que.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new tl(gl.M(20.0f), qoaVar);
        this.x = new tl(gl.M(20.0f), qoaVar);
        qoa qoaVar2 = new qoa(context);
        this.c = qoaVar2;
        qoaVar2.setTextSize(15);
        qoaVar2.setGravity((sc6.a0 ? 5 : 3) | 48);
        boolean z6 = sc6.a0;
        addView(qoaVar2, que.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = pqb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i7, kqbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = sc6.a0;
        addView(imageView, que.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = sc6.a0;
            addView(checkBoxSquare, que.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.e = xg2Var;
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            xg2Var.b(-1, pqb.d6, pqb.k7);
            boolean z9 = sc6.a0;
            addView(xg2Var, que.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            nrb.s(imageView2, pqb.Fi, kqbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = sc6.a0;
            addView(imageView2, que.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            g1f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            nrb.X(textView2, pqb.li, kqbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = sc6.a0;
            addView(textView2, que.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? pqb.ui : z ? pqb.ti : (z3 && TextUtils.isEmpty(str)) ? pqb.Fi : pqb.ce;
        kqb kqbVar = this.E;
        int v0 = pqb.v0(i, kqbVar);
        nrb.X(textView, i, kqbVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(gl.M(6.0f), gl.M(0.66f), gl.M(6.0f), gl.M(1.0f));
            textView.setTranslationX(gl.M(6.0f));
            ShapeDrawable b0 = pqb.b0(gl.M(32.0f), pqb.p1(0.12f, v0));
            jrb K = nrb.K(0.12f, i);
            textView.setBackground(b0);
            nrb.j(textView, b0, K, null, kqbVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(sc6.M0(2131754375, null));
            textView.setPadding(gl.M(6.0f), gl.M(0.66f), gl.M(6.0f), gl.M(1.0f));
            textView.setTranslationX(gl.M(6.0f));
            hf0 Y = pqb.Y(pqb.p1(0.12f, v0), gl.M(32.0f), gl.M(32.0f));
            jrb K2 = nrb.K(0.12f, i);
            textView.setBackground(Y);
            nrb.j(textView, Y, null, K2, kqbVar);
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

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.Zl));
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.k7));
        hashSet.add(Integer.valueOf(pqb.ui));
        hashSet.add(Integer.valueOf(pqb.ti));
        hashSet.add(Integer.valueOf(pqb.ce));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        mb0 mb0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mb0Var.getLayoutParams();
        layoutParams.leftMargin = gl.M(sc6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = gl.M(sc6.a0 ? i + 7 : 0.0f);
        mb0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = sc6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = gl.M(i3);
        if (sc6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = gl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = gl.M(sc6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = gl.M(sc6.a0 ? i + 64 + i2 : 28.0f);
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) xg2Var.getLayoutParams();
            layoutParams4.leftMargin = gl.M(sc6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = gl.M(sc6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            if (xg2Var.getVisibility() != 0) {
                xg2Var.setVisibility(0);
            }
            xg2Var.a(z, z2);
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
        qoa qoaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            qoaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && qoaVar != null) {
            try {
                charSequence = yv3.m(charSequence, qoaVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            lr3.a(canvas, pqb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(qr7 qr7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = qr7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = qr7Var.c <= 0 ? qr7Var.f ? sc6.M0(2131747759, null) : sc6.M0(2131747760, null) : sc6.M0(2131747764, null);
        } else {
            boolean z3 = qr7Var.b;
            int i2 = qr7Var.c;
            int i3 = qr7Var.a;
            int i4 = 2131747575;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747620;
                } else if (z3) {
                    M0 = sc6.M0(2131747637, null);
                }
                M0 = sc6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? sc6.M0(2131747637, null) : sc6.M0(2131747575, null) : currentTime < 3600 ? sc6.a0("WillUnmuteIn", null, 2131742488, sc6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? sc6.a0("WillUnmuteIn", null, 2131742488, sc6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? sc6.a0("WillUnmuteIn", null, 2131742488, sc6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = sc6.M0(2131747613, null);
            }
            if (qr7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (fg3.B(qr7Var.d)) {
            TLRPC.EncryptedChat a1 = ce7.s1(i).a1(Integer.valueOf((int) (qr7Var.d & 4294967295L)));
            if (a1 == null || (X1 = ce7.s1(i).X1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(X1, charSequence, M0, false);
            return;
        }
        if (fg3.D(qr7Var.d)) {
            Object X12 = ce7.s1(i).X1(Long.valueOf(qr7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = ce7.s1(i).M0(Long.valueOf(-qr7Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, tac tacVar, boolean z) {
        CharSequence M0;
        long j = tacVar.y;
        if (j > 0) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
            String p = cec.p(X1);
            if (X1 != null) {
                d(X1, null, !TextUtils.isEmpty(p) ? b00.i("@", p) : X1.bot ? sc6.M0(2131753141, null) : X1.contact ? sc6.M0(2131750749, null) : sc6.M0(2131750676, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = ce7.s1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = fd2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? sc6.H(',', "Subscribers", i2) : sc6.H(',', "Members", i2);
            } else {
                M0 = !fd2.t0(M02) ? (!fd2.T(M02) || M02.megagroup) ? sc6.M0(2131748387, null) : sc6.M0(2131752291, null) : (!fd2.T(M02) || M02.megagroup) ? sc6.M0(2131748384, null) : sc6.M0(2131752280, null);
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
            i += gl.M(6.0f);
        }
        if (sc6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (sc6.a0) {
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
            this.W = fd2.Y(chat2);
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
            int i3 = ce7.s5;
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
                    str3 = gl.D2(gl.B2(cec.r(user)));
                } else {
                    str3 = gl.D2(gl.B2(chat == null ? "" : chat.title));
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
        qoa qoaVar = this.c;
        qoa qoaVar2 = this.b;
        rb0 rb0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) qoaVar2.getLayoutParams()).topMargin = gl.M(19.0f);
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
            ((FrameLayout.LayoutParams) qoaVar2.getLayoutParams()).topMargin = gl.M(10.0f);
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
                if (this.L && cec.D(user)) {
                    qoaVar2.l(sc6.M0(2131745621, null), true);
                    qoaVar.l(null, false);
                    rb0Var2.f(1);
                    de0Var2.n(null, "50_50", rb0Var2, user);
                    ((FrameLayout.LayoutParams) qoaVar2.getLayoutParams()).topMargin = gl.M(19.0f);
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
        kqb kqbVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = gl.v1(charSequence3, str6, kqbVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = yv3.m(charSequence3, qoaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                qoaVar2.l(charSequence3, z3);
            }
            z3 = false;
            qoaVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? cec.r(user) : gl.D2(gl.B2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String D2 = gl.D2(gl.B2(str));
                this.N = D2;
                str2 = D2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = gl.v1(str2, str7, kqbVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = yv3.m(charSequence4, qoaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                qoaVar2.l(charSequence4, z2);
            }
            z2 = false;
            qoaVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? fg3.c(user) : chat != null ? fg3.c(chat) : 0L;
        tl tlVar = this.w;
        if (c3 == 0) {
            tlVar.g(r10, false);
            qoaVar2.setLeftDrawable((Drawable) r10);
        } else {
            tlVar.j(c3, false);
            tlVar.k(Integer.valueOf(pqb.v0(pqb.z9, kqbVar)));
            qoaVar2.setLeftDrawable(tlVar);
        }
        int i5 = this.Q;
        if (user != null) {
            ce7.s1(i5);
            if (ce7.F2(user) && !ce7.s1(i5).M3()) {
                if (fg3.f(user.emoji_status) != 0) {
                    long f = fg3.f(user.emoji_status);
                    tl tlVar2 = this.x;
                    tlVar2.j(f, false);
                    tlVar2.k(Integer.valueOf(pqb.v0(pqb.z9, kqbVar)));
                    qoaVar2.i(tlVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        kdc kdcVar = new kdc(gl.M(14.0f), gl.M(14.0f), this.s);
                        this.s = kdcVar;
                        nrb.x(this, kdcVar, pqb.z9, kqbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    qoaVar2.i(this.s);
                }
                qoaVar2.setRightDrawableTopPadding(-gl.M(0.5f));
                if (this.J == null) {
                    qoaVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = gl.v1(charSequence5, str8, kqbVar);
                    }
                    i2 = 0;
                    qoaVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    qoaVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        qoaVar.l(sc6.M0(2131752919, r10), false);
                    } else {
                        i2 = 0;
                        qoaVar.l(sc6.M0(2131752920, r10), false);
                    }
                } else if (user.id == pdc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || ce7.s1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    qoaVar.setTextColor(this.S);
                    qoaVar.l(sc6.M0(2131747545, r10), false);
                } else {
                    qoaVar.setTextColor(this.R);
                    i2 = 0;
                    qoaVar.l(sc6.d0(i5, user, r10, r10), false);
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
                de0Var.setRoundRadius(!this.W ? gl.M(12.777778f) : (chat == null || !chat.forum) ? gl.M(24.0f) : gl.M(14.0f));
                nrb.W(qoaVar2, pqb.G6, kqbVar);
            }
        }
        qoaVar2.i(r10);
        qoaVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        de0Var.setRoundRadius(!this.W ? gl.M(12.777778f) : (chat == null || !chat.forum) ? gl.M(24.0f) : gl.M(14.0f));
        nrb.W(qoaVar2, pqb.G6, kqbVar);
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
        ep7.e().b(this, ep7.l4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(68.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            xg2 xg2Var = this.e;
            if (xg2Var != null && xg2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(xg2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        qoa qoaVar = this.b;
        if (qoaVar != null) {
            CharSequence text = qoaVar.getText();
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
        qoa qoaVar2 = this.c;
        if (qoaVar2 != null) {
            CharSequence text3 = qoaVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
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
        qoa qoaVar = this.b;
        qoaVar.setTextSize(15);
        boolean z = sc6.a0;
        qoaVar.setLayoutParams(que.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        qoa qoaVar2 = this.c;
        qoaVar2.setTextSize(13);
        boolean z2 = sc6.a0;
        qoaVar2.setLayoutParams(que.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = gl.M(22.0f);
        mb0 mb0Var = this.a;
        mb0Var.setRoundRadius(M);
        boolean z3 = sc6.a0;
        mb0Var.setLayoutParams(que.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            boolean z4 = sc6.a0;
            xg2Var.setLayoutParams(que.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            g1f.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = pqb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            kqb kqbVar = this.E;
            nrb.s(imageView3, i, kqbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = pqb.i6;
            nrb.R(imageView4, pqb.f0(pqb.v0(i2, kqbVar), 5, -1), null, nrb.M(i2), kqbVar);
            ImageView imageView5 = this.y;
            boolean z = sc6.a0;
            addView(imageView5, que.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // hqb
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            kqb kqbVar = this.E;
            if (!this.b0) {
                this.R = pqb.v0(pqb.y6, kqbVar);
                this.S = pqb.v0(pqb.Zl, kqbVar);
            }
            qoa qoaVar = this.c;
            if (qoaVar != null) {
                int textColor = qoaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    qoaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    qoaVar.setTextColor(this.R);
                }
            }
            mb0 mb0Var = this.a;
            if (mb0Var != null) {
                mb0Var.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public mdc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
