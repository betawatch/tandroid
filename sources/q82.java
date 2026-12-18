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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q82 extends jm9 {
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
    public final bn0 x = new bn0(this, 5);

    public q82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override // jm9
    public final boolean E(bn9 bn9Var) {
        n15 n15Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (chatAttachAlertPhotoLayout.C0()) {
            return false;
        }
        return (!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((n15Var = chatAttachAlertPhotoLayout.o1) != null && n15Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30;
    }

    @Override // jm9
    public final String F(int i) {
        p07 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (arrayList.isEmpty()) {
                    n15 n15Var = chatAttachAlertPhotoLayout.o1;
                    if (n15Var != null) {
                        q15[] q15VarArr = n15Var.e;
                        if (q15VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.A(q15VarArr[0]);
                        }
                    }
                } else {
                    N = (p07) arrayList.get(0);
                }
            } else {
                n15 n15Var2 = chatAttachAlertPhotoLayout.o1;
                if (n15Var2 != null) {
                    q15[] q15VarArr2 = n15Var2.e;
                    if (q15VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.A(q15VarArr2[q15VarArr2.length - 1]);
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
        return on6.e0(j, true);
    }

    @Override // jm9
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * r2)) - (bn9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = bn9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // jm9
    public final float H(bn9 bn9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (bn9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            if (RecyclerView.U(bn9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / i) * i2) - r4.getTop()) / ((ceil * i2) - (bn9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // jm9
    public final void J(bn9 bn9Var) {
        p07 p07Var;
        this.w = false;
        int childCount = bn9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bn9Var.getChildAt(i);
            if (childAt instanceof mn8) {
                mn8 mn8Var = (mn8) childAt;
                if (mn8Var.s && (p07Var = mn8Var.N) != null) {
                    p07Var.j(mn8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // jm9
    public final void K() {
        this.w = true;
    }

    public final void L(mn8 mn8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this != chatAttachAlertPhotoLayout.V || chatAttachAlertPhotoLayout.C0() || (O != 0 && O != chatAttachAlertPhotoLayout.a1 - 1)) {
            mn8Var.setClipToOutline(false);
            mn8Var.setOutlineProvider(null);
        } else {
            mn8Var.setOutlineProvider(this.x);
            mn8Var.setClipToOutline(true);
            mn8Var.invalidateOutline();
        }
    }

    public final lm9 M() {
        mn8 mn8Var = new mn8(this.c, this.y.c);
        mn8Var.setFastScrollDelegate(new wf1((Object) this, (byte) 17));
        mn8Var.setDelegate(new g21((Object) this, (Object) mn8Var, (byte) 26));
        return new lm9(mn8Var);
    }

    public final p07 N(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.a1) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.w0(i);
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

    @Override // gn9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        q82 q82Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == q82Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == q82Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            n15 n15Var = chatAttachAlertPhotoLayout.o1;
            if (n15Var != null) {
                i += n15Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == q82Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        q82 q82Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == q82Var) {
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
                if (this == q82Var || i != this.n - 1) {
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
        if (this == q82Var) {
        }
        if (!z) {
        }
    }

    @Override // gn9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.W.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) && chatAttachAlertPhotoLayout.K0) ? 4 : 0);
        }
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        int i2 = co9Var.f;
        View view = co9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((gn8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((p15) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                    return;
                }
                return;
            } else {
                hn8 hn8Var = (hn8) view;
                hn8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                hn8Var.setType((z && chatAttachAlertPhotoLayout.j1 && i == 0) ? 0 : 1);
                return;
            }
        }
        int Q = Q(i);
        mn8 mn8Var = (mn8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            mn8Var.f();
        } else {
            mn8Var.setIsVertical(chatAttachAlertPhotoLayout.O.o);
        }
        if (d42Var.c2 != 0 || d42Var.f2 || d42Var.L0) {
            mn8Var.getCheckBox().setVisibility(8);
        } else {
            mn8Var.getCheckBox().setVisibility(0);
        }
        p07 w0 = chatAttachAlertPhotoLayout.w0(Q);
        if (w0 == null) {
            return;
        }
        int i3 = w0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        mn8Var.h(w0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, Q == b() - 1, d42Var != null && d42Var.r1);
        if ((d42Var.n1 instanceof zw1) && d42Var.a3) {
            mn8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            mn8Var.e(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && w0.b) {
            mn8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.M0 || w0.b) {
            mn8Var.setAlpha(1.0f);
        } else {
            mn8Var.setAlpha(0.3f);
        }
        mn8Var.setUnderColor(d42Var.i4);
        mn8Var.getImageView().setTag(Integer.valueOf(Q));
        mn8Var.setTag(Integer.valueOf(Q));
        L(mn8Var, Q);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        f6c f6cVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return M();
            }
            lm9 lm9Var = (lm9) arrayList.get(0);
            arrayList.remove(0);
            return lm9Var;
        }
        Context context = this.c;
        if (i == 1) {
            gn8 gn8Var = new gn8(context);
            gn8Var.setFocusable(true);
            gn8Var.a = cm.M(0.0f);
            return new lm9(gn8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new lm9(new wb(b, context, this));
        }
        if (i == 4) {
            d42Var.getClass();
            return new lm9(new p82(context));
        }
        if (i == 5) {
            return new lm9(new View(context));
        }
        if (i == 7) {
            p15 p15Var = new p15(context, d42Var.Q2);
            p15Var.setLayoutParams(new on9(-1, cm.M(400.0f)));
            p15Var.setGravity(17);
            p15Var.isClickable();
            p15Var.b.setOnClickListener(new kk3(new n72(chatAttachAlertPhotoLayout, (byte) 6), (byte) 23));
            p15Var.a.setOnClickListener(new kk3(new n72(chatAttachAlertPhotoLayout, (byte) 7), (byte) 24));
            byte b2 = 18;
            p15Var.c.setOnClickListener(new tj3(p15Var, new di2(this, b2), b2));
            return new lm9(p15Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            boolean z = ChatAttachAlertPhotoLayout.T1;
            frameLayout.setLayoutParams(new on9(-1, cm.M(56.0f)));
            f71 f71Var = new f71(f6cVar, context, true);
            f71Var.setUseWrapContent(true);
            f71Var.f();
            f71Var.setPadding(cm.M(28.0f), 0, cm.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new mq2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) on6.M0(2131750408, null));
            f71Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(f71Var, zdf.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new lm9(frameLayout);
        }
        hn8 hn8Var = new hn8(context);
        ImageView imageView = new ImageView(context);
        hn8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = j6c.U9;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i2, f6cVar, mode);
        hn8Var.addView(imageView, zdf.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        hn8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        m7c.s(imageView2, j6c.V9, f6cVar, mode);
        hn8Var.addView(imageView2, zdf.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        hn8Var.c = textView;
        m7c.X(textView, j6c.W9, f6cVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        hn8Var.addView(textView, zdf.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        hn8Var.d = cm.M(80.0f);
        return new lm9(hn8Var);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        if (co9Var.a instanceof gn8) {
            this.y.i0.m();
        }
    }
}
