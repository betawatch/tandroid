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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class kic extends FrameLayout implements nt7, evb {
    public final hvb E;
    public final pc0 F;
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
    public final kc0 a;
    public boolean a0;
    public final gta b;
    public boolean b0;
    public final gta c;
    public final ImageView d;
    public final di2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final cm w;
    public final cm x;
    public ImageView y;

    public kic(int i, int i2, hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = nic.t0;
        this.U = new o92(this);
        this.E = hvbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            tg4.x(textView, lvb.Ji, hvbVar, 1, 14.0f);
            textView.setBackground(dvb.f(lvb.Fi, 14.0f));
            textView.setText(ag6.M0(2131754479, null));
            textView.setPadding(pl.M(17.0f), 0, pl.M(17.0f), 0);
            boolean z3 = ag6.a0;
            addView(textView, j0f.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + pl.M(48.0f)) / pl.p);
        } else {
            i3 = 0;
        }
        this.R = lvb.v0(lvb.y6, hvbVar);
        this.S = lvb.v0(lvb.Zl, hvbVar);
        this.F = new pc0((hvb) null);
        kc0 kc0Var = new kc0((byte) 10, context, this);
        this.a = kc0Var;
        kc0Var.setRoundRadius(pl.M(24.0f));
        boolean z4 = ag6.a0;
        addView(kc0Var, j0f.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        gta gtaVar = new gta(context);
        this.b = gtaVar;
        jwb.W(gtaVar, lvb.G6, hvbVar);
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(16);
        gtaVar.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z5 = ag6.a0;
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
        addView(gtaVar, j0f.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new cm(pl.M(20.0f), gtaVar);
        this.x = new cm(pl.M(20.0f), gtaVar);
        gta gtaVar2 = new gta(context);
        this.c = gtaVar2;
        gtaVar2.setTextSize(15);
        gtaVar2.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z6 = ag6.a0;
        addView(gtaVar2, j0f.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = lvb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView, i7, hvbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = ag6.a0;
        addView(imageView, j0f.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = ag6.a0;
            addView(checkBoxSquare, j0f.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            di2 di2Var = new di2(21, hvbVar, context);
            this.e = di2Var;
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            di2Var.b(-1, lvb.d6, lvb.k7);
            boolean z9 = ag6.a0;
            addView(di2Var, j0f.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            jwb.s(imageView2, lvb.Fi, hvbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = ag6.a0;
            addView(imageView2, j0f.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            x6f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            jwb.X(textView2, lvb.li, hvbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = ag6.a0;
            addView(textView2, j0f.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? lvb.ui : z ? lvb.ti : (z3 && TextUtils.isEmpty(str)) ? lvb.Fi : lvb.ce;
        hvb hvbVar = this.E;
        int v0 = lvb.v0(i, hvbVar);
        jwb.X(textView, i, hvbVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(pl.M(6.0f), pl.M(0.66f), pl.M(6.0f), pl.M(1.0f));
            textView.setTranslationX(pl.M(6.0f));
            ShapeDrawable b0 = lvb.b0(pl.M(32.0f), lvb.p1(0.12f, v0));
            fwb K = jwb.K(0.12f, i);
            textView.setBackground(b0);
            jwb.j(textView, b0, K, null, hvbVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(ag6.M0(2131754375, null));
            textView.setPadding(pl.M(6.0f), pl.M(0.66f), pl.M(6.0f), pl.M(1.0f));
            textView.setTranslationX(pl.M(6.0f));
            fg0 Y = lvb.Y(lvb.p1(0.12f, v0), pl.M(32.0f), pl.M(32.0f));
            fwb K2 = jwb.K(0.12f, i);
            textView.setBackground(Y);
            jwb.j(textView, Y, null, K2, hvbVar);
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

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.Zl));
        hashSet.add(Integer.valueOf(lvb.d6));
        hashSet.add(Integer.valueOf(lvb.k7));
        hashSet.add(Integer.valueOf(lvb.ui));
        hashSet.add(Integer.valueOf(lvb.ti));
        hashSet.add(Integer.valueOf(lvb.ce));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        kc0 kc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kc0Var.getLayoutParams();
        layoutParams.leftMargin = pl.M(ag6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = pl.M(ag6.a0 ? i + 7 : 0.0f);
        kc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = ag6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = pl.M(i3);
        if (ag6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = pl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = pl.M(ag6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = pl.M(ag6.a0 ? i + 64 + i2 : 28.0f);
        di2 di2Var = this.e;
        if (di2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) di2Var.getLayoutParams();
            layoutParams4.leftMargin = pl.M(ag6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = pl.M(ag6.a0 ? i + 32 + i2 : 0.0f);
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
        gta gtaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            gtaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && gtaVar != null) {
            try {
                charSequence = ux3.m(charSequence, gtaVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.n4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            et3.a(canvas, lvb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(dw7 dw7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = dw7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = dw7Var.c <= 0 ? dw7Var.f ? ag6.M0(2131747714, null) : ag6.M0(2131747715, null) : ag6.M0(2131747719, null);
        } else {
            boolean z3 = dw7Var.b;
            int i2 = dw7Var.c;
            int i3 = dw7Var.a;
            int i4 = 2131747530;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747575;
                } else if (z3) {
                    M0 = ag6.M0(2131747592, null);
                }
                M0 = ag6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? ag6.M0(2131747592, null) : ag6.M0(2131747530, null) : currentTime < 3600 ? ag6.a0("WillUnmuteIn", null, 2131742364, ag6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? ag6.a0("WillUnmuteIn", null, 2131742364, ag6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? ag6.a0("WillUnmuteIn", null, 2131742364, ag6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = ag6.M0(2131747568, null);
            }
            if (dw7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (uh3.B(dw7Var.d)) {
            TLRPC.EncryptedChat a1 = kh7.s1(i).a1(Integer.valueOf((int) (dw7Var.d & 4294967295L)));
            if (a1 == null || (X1 = kh7.s1(i).X1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(X1, charSequence, M0, false);
            return;
        }
        if (uh3.D(dw7Var.d)) {
            Object X12 = kh7.s1(i).X1(Long.valueOf(dw7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = kh7.s1(i).M0(Long.valueOf(-dw7Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, rfc rfcVar, boolean z) {
        CharSequence M0;
        long j = rfcVar.y;
        if (j > 0) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
            String p = bjc.p(X1);
            if (X1 != null) {
                d(X1, null, !TextUtils.isEmpty(p) ? a10.i("@", p) : X1.bot ? ag6.M0(2131753141, null) : X1.contact ? ag6.M0(2131750749, null) : ag6.M0(2131750676, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = kh7.s1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = ne2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? ag6.H(',', "Subscribers", i2) : ag6.H(',', "Members", i2);
            } else {
                M0 = !ne2.t0(M02) ? (!ne2.T(M02) || M02.megagroup) ? ag6.M0(2131748384, null) : ag6.M0(2131752291, null) : (!ne2.T(M02) || M02.megagroup) ? ag6.M0(2131748381, null) : ag6.M0(2131752280, null);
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
            i += pl.M(6.0f);
        }
        if (ag6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (ag6.a0) {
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
        bf0 bf0Var;
        pc0 pc0Var;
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
            int i3 = kh7.u5;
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
                    str3 = pl.E2(pl.C2(bjc.r(user)));
                } else {
                    str3 = pl.E2(pl.C2(chat == null ? "" : chat.title));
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
        bf0 bf0Var2 = this.a;
        gta gtaVar = this.c;
        gta gtaVar2 = this.b;
        pc0 pc0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) gtaVar2.getLayoutParams()).topMargin = pl.M(19.0f);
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
                    pc0Var2.f(11);
                    break;
                case 1:
                    pc0Var2.f(6);
                    break;
                case 2:
                    pc0Var2.f(5);
                    break;
                case 3:
                    pc0Var2.f(4);
                    break;
                case 4:
                    pc0Var2.f(24);
                    break;
                case 5:
                    pc0Var2.f(8);
                    break;
                case 6:
                    pc0Var2.f(10);
                    break;
                case 7:
                    pc0Var2.f(9);
                    break;
                case '\b':
                    pc0Var2.f(23);
                    break;
                case '\t':
                    pc0Var2.f(7);
                    break;
            }
            bf0Var2.p(null, "50_50", pc0Var2);
            this.J = "";
            pc0Var = pc0Var2;
            bf0Var = bf0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) gtaVar2.getLayoutParams()).topMargin = pl.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    pc0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.I;
                    int i4 = this.K;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        bf0Var = bf0Var2;
                        pc0Var = pc0Var2;
                        pc0Var.j(j, charSequence2, null, null);
                    } else {
                        bf0Var = bf0Var2;
                        long j2 = i4;
                        pc0Var = pc0Var2;
                        pc0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.L && bjc.D(user)) {
                    gtaVar2.l(ag6.M0(2131745573, null), true);
                    gtaVar.l(null, false);
                    pc0Var2.f(1);
                    bf0Var2.n(null, "50_50", pc0Var2, user);
                    ((FrameLayout.LayoutParams) gtaVar2.getLayoutParams()).topMargin = pl.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                pc0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.O = userStatus3.expires;
                } else {
                    this.O = 0;
                }
            }
            pc0Var = pc0Var2;
            bf0Var = bf0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.I;
        hvb hvbVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = pl.w1(charSequence3, str6, hvbVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = ux3.m(charSequence3, gtaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                gtaVar2.l(charSequence3, z3);
            }
            z3 = false;
            gtaVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? bjc.r(user) : pl.E2(pl.C2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String E2 = pl.E2(pl.C2(str));
                this.N = E2;
                str2 = E2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = pl.w1(str2, str7, hvbVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = ux3.m(charSequence4, gtaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                gtaVar2.l(charSequence4, z2);
            }
            z2 = false;
            gtaVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? uh3.c(user) : chat != null ? uh3.c(chat) : 0L;
        cm cmVar = this.w;
        if (c3 == 0) {
            cmVar.g(r10, false);
            gtaVar2.setLeftDrawable((Drawable) r10);
        } else {
            cmVar.j(c3, false);
            cmVar.k(Integer.valueOf(lvb.v0(lvb.z9, hvbVar)));
            gtaVar2.setLeftDrawable(cmVar);
        }
        int i5 = this.Q;
        if (user != null) {
            kh7.s1(i5);
            if (kh7.F2(user) && !kh7.s1(i5).N3()) {
                if (uh3.f(user.emoji_status) != 0) {
                    long f = uh3.f(user.emoji_status);
                    cm cmVar2 = this.x;
                    cmVar2.j(f, false);
                    cmVar2.k(Integer.valueOf(lvb.v0(lvb.z9, hvbVar)));
                    gtaVar2.i(cmVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        iic iicVar = new iic(pl.M(14.0f), pl.M(14.0f), this.s);
                        this.s = iicVar;
                        jwb.x(this, iicVar, lvb.z9, hvbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    gtaVar2.i(this.s);
                }
                gtaVar2.setRightDrawableTopPadding(-pl.M(0.5f));
                if (this.J == null) {
                    gtaVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = pl.w1(charSequence5, str8, hvbVar);
                    }
                    i2 = 0;
                    gtaVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    gtaVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        gtaVar.l(ag6.M0(2131752919, r10), false);
                    } else {
                        i2 = 0;
                        gtaVar.l(ag6.M0(2131752920, r10), false);
                    }
                } else if (user.id == nic.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || kh7.s1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    gtaVar.setTextColor(this.S);
                    gtaVar.l(ag6.M0(2131747500, r10), false);
                } else {
                    gtaVar.setTextColor(this.R);
                    i2 = 0;
                    gtaVar.l(ag6.d0(i5, user, r10, r10), false);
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
                    bf0Var.g(user, pc0Var);
                } else if (chat != null) {
                    bf0Var.g(chat, pc0Var);
                } else {
                    bf0Var.setImageDrawable(pc0Var);
                }
                bf0Var.setRoundRadius(!this.W ? pl.M(12.777778f) : (chat == null || !chat.forum) ? pl.M(24.0f) : pl.M(14.0f));
                jwb.W(gtaVar2, lvb.G6, hvbVar);
            }
        }
        gtaVar2.i(r10);
        gtaVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        bf0Var.setRoundRadius(!this.W ? pl.M(12.777778f) : (chat == null || !chat.forum) ? pl.M(24.0f) : pl.M(14.0f));
        jwb.W(gtaVar2, lvb.G6, hvbVar);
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
        rt7.e().b(this, rt7.n4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.n4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(68.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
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
        gta gtaVar = this.b;
        if (gtaVar != null) {
            CharSequence text = gtaVar.getText();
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
        gta gtaVar2 = this.c;
        if (gtaVar2 != null) {
            CharSequence text3 = gtaVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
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
        gta gtaVar = this.b;
        gtaVar.setTextSize(15);
        boolean z = ag6.a0;
        gtaVar.setLayoutParams(j0f.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        gta gtaVar2 = this.c;
        gtaVar2.setTextSize(13);
        boolean z2 = ag6.a0;
        gtaVar2.setLayoutParams(j0f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = pl.M(22.0f);
        kc0 kc0Var = this.a;
        kc0Var.setRoundRadius(M);
        boolean z3 = ag6.a0;
        kc0Var.setLayoutParams(j0f.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        di2 di2Var = this.e;
        if (di2Var != null) {
            boolean z4 = ag6.a0;
            di2Var.setLayoutParams(j0f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            x6f.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = lvb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            hvb hvbVar = this.E;
            jwb.s(imageView3, i, hvbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = lvb.i6;
            jwb.R(imageView4, lvb.f0(lvb.v0(i2, hvbVar), 5, -1), null, jwb.M(i2), hvbVar);
            ImageView imageView5 = this.y;
            boolean z = ag6.a0;
            addView(imageView5, j0f.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // evb
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            hvb hvbVar = this.E;
            if (!this.b0) {
                this.R = lvb.v0(lvb.y6, hvbVar);
                this.S = lvb.v0(lvb.Zl, hvbVar);
            }
            gta gtaVar = this.c;
            if (gtaVar != null) {
                int textColor = gtaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    gtaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    gtaVar.setTextColor(this.R);
                }
            }
            kc0 kc0Var = this.a;
            if (kc0Var != null) {
                kc0Var.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public kic(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
