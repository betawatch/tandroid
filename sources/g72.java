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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g72 extends se9 {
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

    public g72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // se9
    public final boolean E(kf9 kf9Var) {
        ly4 ly4Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (chatAttachAlertPhotoLayout.C0()) {
            return false;
        }
        return (!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((ly4Var = chatAttachAlertPhotoLayout.o1) != null && ly4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30;
    }

    @Override // se9
    public final String F(int i) {
        uu6 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (arrayList.isEmpty()) {
                    ly4 ly4Var = chatAttachAlertPhotoLayout.o1;
                    if (ly4Var != null) {
                        oy4[] oy4VarArr = ly4Var.e;
                        if (oy4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.H1(oy4VarArr[0]);
                        }
                    }
                } else {
                    N = (uu6) arrayList.get(0);
                }
            } else {
                ly4 ly4Var2 = chatAttachAlertPhotoLayout.o1;
                if (ly4Var2 != null) {
                    oy4[] oy4VarArr2 = ly4Var2.e;
                    if (oy4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.H1(oy4VarArr2[oy4VarArr2.length - 1]);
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
        return ki6.e0(j, true);
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * r2)) - (kf9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = kf9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // se9
    public final float H(kf9 kf9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (kf9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            if (RecyclerView.U(kf9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / i) * i2) - r4.getTop()) / ((ceil * i2) - (kf9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // se9
    public final void J(kf9 kf9Var) {
        uu6 uu6Var;
        this.w = false;
        int childCount = kf9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = kf9Var.getChildAt(i);
            if (childAt instanceof lg8) {
                lg8 lg8Var = (lg8) childAt;
                if (lg8Var.s && (uu6Var = lg8Var.N) != null) {
                    uu6Var.j(lg8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // se9
    public final void K() {
        this.w = true;
    }

    public final void L(lg8 lg8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this != chatAttachAlertPhotoLayout.V || chatAttachAlertPhotoLayout.C0() || (O != 0 && O != chatAttachAlertPhotoLayout.a1 - 1)) {
            lg8Var.setClipToOutline(false);
            lg8Var.setOutlineProvider(null);
        } else {
            lg8Var.setOutlineProvider(this.x);
            lg8Var.setClipToOutline(true);
            lg8Var.invalidateOutline();
        }
    }

    public final ue9 M() {
        lg8 lg8Var = new lg8(this.c, this.y.c);
        lg8Var.setFastScrollDelegate(new ld1((Object) this, (byte) 19));
        lg8Var.setDelegate(new y11((Object) this, (Object) lg8Var, (byte) 26));
        return new ue9(lg8Var);
    }

    public final uu6 N(int i) {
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

    @Override // of9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        g72 g72Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == g72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == g72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            ly4 ly4Var = chatAttachAlertPhotoLayout.o1;
            if (ly4Var != null) {
                i += ly4Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == g72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        g72 g72Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == g72Var) {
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
                if (this == g72Var || i != this.n - 1) {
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
        if (this == g72Var) {
        }
        if (!z) {
        }
    }

    @Override // of9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.W.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) && chatAttachAlertPhotoLayout.K0) ? 4 : 0);
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((fg8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((ny4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                    return;
                }
                return;
            } else {
                gg8 gg8Var = (gg8) view;
                gg8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                gg8Var.setType((z && chatAttachAlertPhotoLayout.j1 && i == 0) ? 0 : 1);
                return;
            }
        }
        int Q = Q(i);
        lg8 lg8Var = (lg8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            lg8Var.f();
        } else {
            lg8Var.setIsVertical(chatAttachAlertPhotoLayout.O.o);
        }
        if (v22Var.c2 != 0 || v22Var.f2 || v22Var.L0) {
            lg8Var.getCheckBox().setVisibility(8);
        } else {
            lg8Var.getCheckBox().setVisibility(0);
        }
        uu6 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i3 = x0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        lg8Var.h(x0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, Q == b() - 1, v22Var != null && v22Var.r1);
        if ((v22Var.n1 instanceof yv1) && v22Var.a3) {
            lg8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            lg8Var.e(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            lg8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.M0 || x0.b) {
            lg8Var.setAlpha(1.0f);
        } else {
            lg8Var.setAlpha(0.3f);
        }
        lg8Var.setUnderColor(v22Var.i4);
        lg8Var.getImageView().setTag(Integer.valueOf(Q));
        lg8Var.setTag(Integer.valueOf(Q));
        L(lg8Var, Q);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        wie wieVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return M();
            }
            ue9 ue9Var = (ue9) arrayList.get(0);
            arrayList.remove(0);
            return ue9Var;
        }
        Context context = this.c;
        if (i == 1) {
            fg8 fg8Var = new fg8(context);
            fg8Var.setFocusable(true);
            fg8Var.a = nm.M(0.0f);
            return new ue9(fg8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new ue9(new ub(b, context, this));
        }
        if (i == 4) {
            v22Var.getClass();
            return new ue9(new f72(context));
        }
        if (i == 5) {
            return new ue9(new View(context));
        }
        if (i == 7) {
            ny4 ny4Var = new ny4(context, v22Var.Q2);
            ny4Var.setLayoutParams(new wf9(-1, nm.M(400.0f)));
            ny4Var.setGravity(17);
            ny4Var.isClickable();
            ny4Var.b.setOnClickListener(new th3(new d62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
            ny4Var.a.setOnClickListener(new th3(new d62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
            byte b2 = 18;
            ny4Var.c.setOnClickListener(new uh3(ny4Var, new mg2(this, b2), b2));
            return new ue9(ny4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            boolean z = ChatAttachAlertPhotoLayout.T1;
            frameLayout.setLayoutParams(new wf9(-1, nm.M(56.0f)));
            v61 v61Var = new v61(wieVar, context, true);
            v61Var.setUseWrapContent(true);
            v61Var.f();
            v61Var.setPadding(nm.M(28.0f), 0, nm.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new so2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131750361, null));
            v61Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(v61Var, nqh.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new ue9(frameLayout);
        }
        gg8 gg8Var = new gg8(context);
        ImageView imageView = new ImageView(context);
        gg8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = aje.U9;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView, i2, wieVar, mode);
        gg8Var.addView(imageView, nqh.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        gg8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        cke.s(imageView2, aje.V9, wieVar, mode);
        gg8Var.addView(imageView2, nqh.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        gg8Var.c = textView;
        cke.X(textView, aje.W9, wieVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        gg8Var.addView(textView, nqh.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        gg8Var.d = nm.M(80.0f);
        return new ue9(gg8Var);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        if (kg9Var.a instanceof fg8) {
            this.y.i0.m();
        }
    }
}
