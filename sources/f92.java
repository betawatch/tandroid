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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f92 extends xm9 {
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
    public final yn0 x = new yn0(this, 5);

    public f92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // xm9
    public final boolean E(pn9 pn9Var) {
        k25 k25Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (chatAttachAlertPhotoLayout.C0()) {
            return false;
        }
        return (!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((k25Var = chatAttachAlertPhotoLayout.o1) != null && k25Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30;
    }

    @Override // xm9
    public final String F(int i) {
        f17 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (arrayList.isEmpty()) {
                    k25 k25Var = chatAttachAlertPhotoLayout.o1;
                    if (k25Var != null) {
                        n25[] n25VarArr = k25Var.e;
                        if (n25VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.a(n25VarArr[0]);
                        }
                    }
                } else {
                    N = (f17) arrayList.get(0);
                }
            } else {
                k25 k25Var2 = chatAttachAlertPhotoLayout.o1;
                if (k25Var2 != null) {
                    n25[] n25VarArr2 = k25Var2.e;
                    if (n25VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.a(n25VarArr2[n25VarArr2.length - 1]);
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
        return oo6.e0(j, true);
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * r2)) - (pn9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = pn9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // xm9
    public final float H(pn9 pn9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (pn9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            if (RecyclerView.U(pn9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / i) * i2) - r4.getTop()) / ((ceil * i2) - (pn9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // xm9
    public final void J(pn9 pn9Var) {
        f17 f17Var;
        this.w = false;
        int childCount = pn9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = pn9Var.getChildAt(i);
            if (childAt instanceof un8) {
                un8 un8Var = (un8) childAt;
                if (un8Var.s && (f17Var = un8Var.N) != null) {
                    f17Var.j(un8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // xm9
    public final void K() {
        this.w = true;
    }

    public final void L(un8 un8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this != chatAttachAlertPhotoLayout.V || chatAttachAlertPhotoLayout.C0() || (O != 0 && O != chatAttachAlertPhotoLayout.a1 - 1)) {
            un8Var.setClipToOutline(false);
            un8Var.setOutlineProvider(null);
        } else {
            un8Var.setOutlineProvider(this.x);
            un8Var.setClipToOutline(true);
            un8Var.invalidateOutline();
        }
    }

    public final zm9 M() {
        un8 un8Var = new un8(this.c, this.y.c);
        un8Var.setFastScrollDelegate(new te1((Object) this, (byte) 19));
        un8Var.setDelegate(new z21((Object) this, (Object) un8Var, (byte) 26));
        return new zm9(un8Var);
    }

    public final f17 N(int i) {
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

    @Override // un9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        f92 f92Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == f92Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == f92Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            k25 k25Var = chatAttachAlertPhotoLayout.o1;
            if (k25Var != null) {
                i += k25Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == f92Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        f92 f92Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == f92Var) {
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
                if (this == f92Var || i != this.n - 1) {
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
        if (this == f92Var) {
        }
        if (!z) {
        }
    }

    @Override // un9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.W.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) && chatAttachAlertPhotoLayout.K0) ? 4 : 0);
        }
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((on8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((m25) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                    return;
                }
                return;
            } else {
                pn8 pn8Var = (pn8) view;
                pn8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                pn8Var.setType((z && chatAttachAlertPhotoLayout.j1 && i == 0) ? 0 : 1);
                return;
            }
        }
        int Q = Q(i);
        un8 un8Var = (un8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            un8Var.f();
        } else {
            un8Var.setIsVertical(chatAttachAlertPhotoLayout.O.o);
        }
        if (s42Var.c2 != 0 || s42Var.f2 || s42Var.L0) {
            un8Var.getCheckBox().setVisibility(8);
        } else {
            un8Var.getCheckBox().setVisibility(0);
        }
        f17 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i3 = x0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        un8Var.h(x0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, Q == b() - 1, s42Var != null && s42Var.r1);
        if ((s42Var.n1 instanceof qx1) && s42Var.a3) {
            un8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            un8Var.e(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            un8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.M0 || x0.b) {
            un8Var.setAlpha(1.0f);
        } else {
            un8Var.setAlpha(0.3f);
        }
        un8Var.setUnderColor(s42Var.i4);
        un8Var.getImageView().setTag(Integer.valueOf(Q));
        un8Var.setTag(Integer.valueOf(Q));
        L(un8Var, Q);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        bqd bqdVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return M();
            }
            zm9 zm9Var = (zm9) arrayList.get(0);
            arrayList.remove(0);
            return zm9Var;
        }
        Context context = this.c;
        if (i == 1) {
            on8 on8Var = new on8(context);
            on8Var.setFocusable(true);
            on8Var.a = an.M(0.0f);
            return new zm9(on8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new zm9(new wb(b, context, this));
        }
        if (i == 4) {
            s42Var.getClass();
            return new zm9(new e92(context));
        }
        if (i == 5) {
            return new zm9(new View(context));
        }
        if (i == 7) {
            m25 m25Var = new m25(context, s42Var.Q2);
            m25Var.setLayoutParams(new co9(-1, an.M(400.0f)));
            m25Var.setGravity(17);
            m25Var.isClickable();
            m25Var.b.setOnClickListener(new ok3(new c82(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
            m25Var.a.setOnClickListener(new ok3(new c82(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
            byte b2 = 18;
            m25Var.c.setOnClickListener(new pk3(m25Var, new xi2(this, b2), b2));
            return new zm9(m25Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            boolean z = ChatAttachAlertPhotoLayout.T1;
            frameLayout.setLayoutParams(new co9(-1, an.M(56.0f)));
            y71 y71Var = new y71(bqdVar, context, true);
            y71Var.setUseWrapContent(true);
            y71Var.f();
            y71Var.setPadding(an.M(28.0f), 0, an.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new gr2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) oo6.M0(2131750361, null));
            y71Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(y71Var, hyg.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new zm9(frameLayout);
        }
        pn8 pn8Var = new pn8(context);
        ImageView imageView = new ImageView(context);
        pn8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = fqd.U9;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView, i2, bqdVar, mode);
        pn8Var.addView(imageView, hyg.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        pn8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        hrd.s(imageView2, fqd.V9, bqdVar, mode);
        pn8Var.addView(imageView2, hyg.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        pn8Var.c = textView;
        hrd.X(textView, fqd.W9, bqdVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        pn8Var.addView(textView, hyg.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        pn8Var.d = an.M(80.0f);
        return new zm9(pn8Var);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        if (qo9Var.a instanceof on8) {
            this.y.i0.m();
        }
    }
}
