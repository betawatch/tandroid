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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h72 extends kg9 {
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
    public final cn0 x = new cn0(this, 5);

    public h72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override // kg9
    public final boolean E(ch9 ch9Var) {
        my4 my4Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (chatAttachAlertPhotoLayout.C0()) {
            return false;
        }
        return (!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((my4Var = chatAttachAlertPhotoLayout.o1) != null && my4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30;
    }

    @Override // kg9
    public final String F(int i) {
        bw6 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (arrayList.isEmpty()) {
                    my4 my4Var = chatAttachAlertPhotoLayout.o1;
                    if (my4Var != null) {
                        py4[] py4VarArr = my4Var.e;
                        if (py4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.I1(py4VarArr[0]);
                        }
                    }
                } else {
                    N = (bw6) arrayList.get(0);
                }
            } else {
                my4 my4Var2 = chatAttachAlertPhotoLayout.o1;
                if (my4Var2 != null) {
                    py4[] py4VarArr2 = my4Var2.e;
                    if (py4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.I1(py4VarArr2[py4VarArr2.length - 1]);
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
        return fj6.e0(j, true);
    }

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * r2)) - (ch9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = ch9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // kg9
    public final float H(ch9 ch9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (ch9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            if (RecyclerView.U(ch9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / i) * i2) - r4.getTop()) / ((ceil * i2) - (ch9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // kg9
    public final void J(ch9 ch9Var) {
        bw6 bw6Var;
        this.w = false;
        int childCount = ch9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ch9Var.getChildAt(i);
            if (childAt instanceof ei8) {
                ei8 ei8Var = (ei8) childAt;
                if (ei8Var.s && (bw6Var = ei8Var.N) != null) {
                    bw6Var.j(ei8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // kg9
    public final void K() {
        this.w = true;
    }

    public final void L(ei8 ei8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this != chatAttachAlertPhotoLayout.V || chatAttachAlertPhotoLayout.C0() || (O != 0 && O != chatAttachAlertPhotoLayout.a1 - 1)) {
            ei8Var.setClipToOutline(false);
            ei8Var.setOutlineProvider(null);
        } else {
            ei8Var.setOutlineProvider(this.x);
            ei8Var.setClipToOutline(true);
            ei8Var.invalidateOutline();
        }
    }

    public final mg9 M() {
        ei8 ei8Var = new ei8(this.c, this.y.c);
        ei8Var.setFastScrollDelegate(new md1((Object) this, (byte) 19));
        ei8Var.setDelegate(new z11((Object) this, (Object) ei8Var, (byte) 26));
        return new mg9(ei8Var);
    }

    public final bw6 N(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.a1) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.x0(i);
    }

    public final int O(int i) {
        boolean z = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && !chatAttachAlertPhotoLayout.j1) {
            i++;
        }
        return chatAttachAlertPhotoLayout.E1 ? i + 1 : i;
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
                int i2 = (!z || i <= chatAttachAlertPhotoLayout.a1) ? i : i - 1;
                if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                    i2--;
                }
                if (chatAttachAlertPhotoLayout.E1) {
                    i2--;
                }
                if (i2 >= 0) {
                    ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                    if (i2 < arrayList.size()) {
                        obj = arrayList.get(i2);
                        if (obj == null) {
                            obj = Integer.valueOf((-1) - d);
                        }
                        objArr[i] = obj;
                        i++;
                    }
                }
                if (chatAttachAlertPhotoLayout.o1 != null) {
                    ArrayList arrayList2 = ChatAttachAlertPhotoLayout.U1;
                    if (i2 >= arrayList2.size()) {
                        int size = i2 - arrayList2.size();
                        Object[] objArr2 = chatAttachAlertPhotoLayout.o1.e;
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
        if (z && i > chatAttachAlertPhotoLayout.a1) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            i--;
        }
        return chatAttachAlertPhotoLayout.E1 ? i - 1 : i;
    }

    @Override // gh9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        h72 h72Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == h72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == h72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            my4 my4Var = chatAttachAlertPhotoLayout.o1;
            if (my4Var != null) {
                i += my4Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == h72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        h72 h72Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == h72Var) {
            return i == 0 ? 7 : 2;
        }
        boolean z2 = this.d;
        if (z2 && i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            return chatAttachAlertPhotoLayout.j1 ? 8 : 1;
        }
        if (this.f) {
            int i3 = chatAttachAlertPhotoLayout.a1;
            if (i == i3) {
                return 5;
            }
            if (i > i3) {
                i2 = i - 1;
                if (z2) {
                    i2--;
                }
                if (!chatAttachAlertPhotoLayout.E1 && i2 == 0) {
                    return 4;
                }
                if (this == h72Var || i != this.n - 1) {
                    return !z ? 3 : 0;
                }
                return 2;
            }
        }
        i2 = i;
        if (z2) {
        }
        if (!chatAttachAlertPhotoLayout.E1) {
        }
        if (this == h72Var) {
        }
        if (!z) {
        }
    }

    @Override // gh9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.W.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) && chatAttachAlertPhotoLayout.K0) ? 4 : 0);
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((xh8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((oy4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                    return;
                }
                return;
            } else {
                yh8 yh8Var = (yh8) view;
                yh8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                yh8Var.setType((z && chatAttachAlertPhotoLayout.j1 && i == 0) ? 0 : 1);
                return;
            }
        }
        int Q = Q(i);
        ei8 ei8Var = (ei8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            ei8Var.f();
        } else {
            ei8Var.setIsVertical(chatAttachAlertPhotoLayout.O.o);
        }
        if (w22Var.c2 != 0 || w22Var.f2 || w22Var.L0) {
            ei8Var.getCheckBox().setVisibility(8);
        } else {
            ei8Var.getCheckBox().setVisibility(0);
        }
        bw6 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i3 = x0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        ei8Var.h(x0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, Q == b() - 1, w22Var != null && w22Var.r1);
        if ((w22Var.n1 instanceof yv1) && w22Var.a3) {
            ei8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            ei8Var.e(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            ei8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.M0 || x0.b) {
            ei8Var.setAlpha(1.0f);
        } else {
            ei8Var.setAlpha(0.3f);
        }
        ei8Var.setUnderColor(w22Var.i4);
        ei8Var.getImageView().setTag(Integer.valueOf(Q));
        ei8Var.setTag(Integer.valueOf(Q));
        L(ei8Var, Q);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        ule uleVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return M();
            }
            mg9 mg9Var = (mg9) arrayList.get(0);
            arrayList.remove(0);
            return mg9Var;
        }
        Context context = this.c;
        if (i == 1) {
            xh8 xh8Var = new xh8(context);
            xh8Var.setFocusable(true);
            xh8Var.a = nm.M(0.0f);
            return new mg9(xh8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new mg9(new ub(b, context, this));
        }
        if (i == 4) {
            w22Var.getClass();
            return new mg9(new g72(context));
        }
        if (i == 5) {
            return new mg9(new View(context));
        }
        if (i == 7) {
            oy4 oy4Var = new oy4(context, w22Var.Q2);
            oy4Var.setLayoutParams(new oh9(-1, nm.M(400.0f)));
            oy4Var.setGravity(17);
            oy4Var.isClickable();
            oy4Var.b.setOnClickListener(new uh3(new e62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
            oy4Var.a.setOnClickListener(new uh3(new e62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
            byte b2 = 18;
            oy4Var.c.setOnClickListener(new vh3(oy4Var, new ng2(this, b2), b2));
            return new mg9(oy4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            boolean z = ChatAttachAlertPhotoLayout.T1;
            frameLayout.setLayoutParams(new oh9(-1, nm.M(56.0f)));
            w61 w61Var = new w61(uleVar, context, true);
            w61Var.setUseWrapContent(true);
            w61Var.f();
            w61Var.setPadding(nm.M(28.0f), 0, nm.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new to2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fj6.M0(2131750361, null));
            w61Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(w61Var, euh.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new mg9(frameLayout);
        }
        yh8 yh8Var = new yh8(context);
        ImageView imageView = new ImageView(context);
        yh8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = yle.U9;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i2, uleVar, mode);
        yh8Var.addView(imageView, euh.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        yh8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        ane.s(imageView2, yle.V9, uleVar, mode);
        yh8Var.addView(imageView2, euh.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        yh8Var.c = textView;
        ane.X(textView, yle.W9, uleVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        yh8Var.addView(textView, euh.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        yh8Var.d = nm.M(80.0f);
        return new mg9(yh8Var);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        if (ci9Var.a instanceof xh8) {
            this.y.i0.m();
        }
    }
}
