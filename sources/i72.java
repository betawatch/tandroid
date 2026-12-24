// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class i72 extends jh9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public final /* synthetic */ ChatAttachAlertPhotoLayout y;
    public final ArrayList h = new ArrayList(8);
    public final km0 x = new km0(this, 5);

    public i72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override // jh9
    public final boolean E(bi9 bi9Var) {
        px4 px4Var;
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (chatAttachAlertPhotoLayout.C0()) {
            return false;
        }
        return (!ChatAttachAlertPhotoLayout.R1.isEmpty() || ((px4Var = chatAttachAlertPhotoLayout.l1) != null && px4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30;
    }

    @Override // jh9
    public final String F(int i) {
        xv6 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.R1;
                if (arrayList.isEmpty()) {
                    px4 px4Var = chatAttachAlertPhotoLayout.l1;
                    if (px4Var != null) {
                        sx4[] sx4VarArr = px4Var.e;
                        if (sx4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.V1.I(sx4VarArr[0]);
                        }
                    }
                } else {
                    N = (xv6) arrayList.get(0);
                }
            } else {
                px4 px4Var2 = chatAttachAlertPhotoLayout.l1;
                if (px4Var2 != null) {
                    sx4[] sx4VarArr2 = px4Var2.e;
                    if (sx4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.V1.I(sx4VarArr2[sx4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (N == null) {
            return "";
        }
        long j = N.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return wi6.e0(j, true);
    }

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.X0) * r2)) - (bi9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.W0 + chatAttachAlertPhotoLayout.Y0.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.X0;
        int paddingTop = bi9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // jh9
    public final float H(bi9 bi9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.X0;
        int ceil = (int) Math.ceil(this.n / i);
        if (bi9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.W0 + chatAttachAlertPhotoLayout.Y0.b;
            if (RecyclerView.U(bi9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / i) * i2) - r4.getTop()) / ((ceil * i2) - (bi9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // jh9
    public final void J(bi9 bi9Var) {
        xv6 xv6Var;
        this.w = false;
        int childCount = bi9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bi9Var.getChildAt(i);
            if (childAt instanceof li8) {
                li8 li8Var = (li8) childAt;
                if (li8Var.s && (xv6Var = li8Var.K) != null) {
                    xv6Var.j(li8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // jh9
    public final void K() {
        this.w = true;
    }

    public final void L(li8 li8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this != chatAttachAlertPhotoLayout.S || chatAttachAlertPhotoLayout.C0() || (O != 0 && O != chatAttachAlertPhotoLayout.X0 - 1)) {
            li8Var.setClipToOutline(false);
            li8Var.setOutlineProvider(null);
        } else {
            li8Var.setOutlineProvider(this.x);
            li8Var.setClipToOutline(true);
            li8Var.invalidateOutline();
        }
    }

    public final lh9 M() {
        li8 li8Var = new li8(this.c, this.y.c);
        li8Var.setFastScrollDelegate(new bf1((Object) this, (byte) 17));
        li8Var.setDelegate(new n11((Object) this, (Object) li8Var, (byte) 26));
        return new lh9(li8Var);
    }

    public final xv6 N(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.X0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.Q1;
        return chatAttachAlertPhotoLayout.x0(i);
    }

    public final int O(int i) {
        boolean z = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1 && !chatAttachAlertPhotoLayout.g1) {
            i++;
        }
        return chatAttachAlertPhotoLayout.B1 ? i + 1 : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object[] P() {
        Object obj;
        int b = b();
        Object[] objArr = new Object[b];
        int i = 0;
        while (i < b) {
            int d = d(i);
            if (d == 0) {
                boolean z = this.f;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
                int i2 = (!z || i <= chatAttachAlertPhotoLayout.X0) ? i : i - 1;
                if (this.d && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
                    i2--;
                }
                if (chatAttachAlertPhotoLayout.B1) {
                    i2--;
                }
                if (i2 >= 0) {
                    ArrayList arrayList = ChatAttachAlertPhotoLayout.R1;
                    if (i2 < arrayList.size()) {
                        obj = arrayList.get(i2);
                        if (obj == null) {
                            obj = Integer.valueOf((-1) - d);
                        }
                        objArr[i] = obj;
                        i++;
                    }
                }
                if (chatAttachAlertPhotoLayout.l1 != null) {
                    ArrayList arrayList2 = ChatAttachAlertPhotoLayout.R1;
                    if (i2 >= arrayList2.size()) {
                        int size = i2 - arrayList2.size();
                        Object[] objArr2 = chatAttachAlertPhotoLayout.l1.e;
                        if (size < objArr2.length) {
                            obj = objArr2[i2 - arrayList2.size()];
                            if (obj == null) {
                            }
                            objArr[i] = obj;
                            i++;
                        }
                    }
                }
            }
            obj = null;
            if (obj == null) {
            }
            objArr[i] = obj;
            i++;
        }
        return objArr;
    }

    public final int Q(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.X0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
            i--;
        }
        return chatAttachAlertPhotoLayout.B1 ? i - 1 : i;
    }

    @Override // gi9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.h1;
        if (z && this == i72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.B1) {
            i++;
        }
        if (z && this == i72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.R1.size();
            px4 px4Var = chatAttachAlertPhotoLayout.l1;
            if (px4Var != null) {
                i += px4Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.X0 && !chatAttachAlertPhotoLayout.g1) {
            this.f = true;
            i++;
        }
        if (this == i72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.h1;
        if (z && this == i72Var) {
            return i == 0 ? 7 : 2;
        }
        boolean z2 = this.d;
        if (z2 && i == 0 && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
            return chatAttachAlertPhotoLayout.g1 ? 8 : 1;
        }
        if (this.f) {
            int i3 = chatAttachAlertPhotoLayout.X0;
            if (i == i3) {
                return 5;
            }
            if (i > i3) {
                i2 = i - 1;
                if (z2) {
                    i2--;
                }
                if (!chatAttachAlertPhotoLayout.B1 && i2 == 0) {
                    return 4;
                }
                if (this == i72Var || i != this.n - 1) {
                    return !z ? 3 : 0;
                }
                return 2;
            }
        }
        i2 = i;
        if (z2) {
        }
        if (!chatAttachAlertPhotoLayout.B1) {
        }
        if (this == i72Var) {
        }
        if (!z) {
        }
    }

    @Override // gi9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.S) {
            chatAttachAlertPhotoLayout.T.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.h1 && chatAttachAlertPhotoLayout.l1 == null) && chatAttachAlertPhotoLayout.H0) ? 4 : 0);
        }
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((fi8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((rx4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.B1);
                    return;
                }
                return;
            } else {
                gi8 gi8Var = (gi8) view;
                gi8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                gi8Var.setType((z && chatAttachAlertPhotoLayout.g1 && i == 0) ? 0 : 1);
                return;
            }
        }
        int Q = Q(i);
        li8 li8Var = (li8) view;
        if (this == chatAttachAlertPhotoLayout.S) {
            li8Var.f();
        } else {
            li8Var.setIsVertical(chatAttachAlertPhotoLayout.L.o);
        }
        if (u22Var.Z1 != 0 || u22Var.c2 || u22Var.I0) {
            li8Var.getCheckBox().setVisibility(8);
        } else {
            li8Var.getCheckBox().setVisibility(0);
        }
        xv6 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i3 = x0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
        li8Var.h(x0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1, Q == b() - 1, u22Var != null && u22Var.o1);
        if ((u22Var.k1 instanceof zv1) && u22Var.X2) {
            li8Var.e(ChatAttachAlertPhotoLayout.T1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            li8Var.e(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && x0.b) {
            li8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.J0 || x0.b) {
            li8Var.setAlpha(1.0f);
        } else {
            li8Var.setAlpha(0.3f);
        }
        li8Var.setUnderColor(u22Var.f4);
        li8Var.getImageView().setTag(Integer.valueOf(Q));
        li8Var.setTag(Integer.valueOf(Q));
        L(li8Var, Q);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        k0c k0cVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return M();
            }
            lh9 lh9Var = (lh9) arrayList.get(0);
            arrayList.remove(0);
            return lh9Var;
        }
        Context context = this.c;
        if (i == 1) {
            fi8 fi8Var = new fi8(context);
            fi8Var.setFocusable(true);
            fi8Var.a = bm.M(0.0f);
            return new lh9(fi8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new lh9(new wb(b, context, this));
        }
        if (i == 4) {
            u22Var.getClass();
            return new lh9(new h72(context));
        }
        if (i == 5) {
            return new lh9(new View(context));
        }
        if (i == 7) {
            rx4 rx4Var = new rx4(context, u22Var.N2);
            rx4Var.setLayoutParams(new oi9(-1, bm.M(400.0f)));
            rx4Var.setGravity(17);
            rx4Var.isClickable();
            rx4Var.b.setOnClickListener(new th3(new f62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 23));
            rx4Var.a.setOnClickListener(new th3(new f62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 24));
            rx4Var.c.setOnClickListener(new bh3(rx4Var, new ah2(this, (byte) 19), (byte) 18));
            return new lh9(rx4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            boolean z = ChatAttachAlertPhotoLayout.Q1;
            frameLayout.setLayoutParams(new oi9(-1, bm.M(56.0f)));
            l61 l61Var = new l61(k0cVar, context, true);
            l61Var.setUseWrapContent(true);
            l61Var.f();
            l61Var.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new gp2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) wi6.M0(2131750395, null));
            l61Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(l61Var, o6f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new lh9(frameLayout);
        }
        gi8 gi8Var = new gi8(context);
        ImageView imageView = new ImageView(context);
        gi8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = p0c.U9;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i2, k0cVar, mode);
        gi8Var.addView(imageView, o6f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        gi8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        r1c.s(imageView2, p0c.V9, k0cVar, mode);
        gi8Var.addView(imageView2, o6f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        gi8Var.c = textView;
        r1c.X(textView, p0c.W9, k0cVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        gi8Var.addView(textView, o6f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        gi8Var.d = bm.M(80.0f);
        return new lh9(gi8Var);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        if (cj9Var.a instanceof fi8) {
            this.y.f0.m();
        }
    }
}
