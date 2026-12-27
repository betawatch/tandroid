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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g92 extends wn9 {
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

    public g92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // wn9
    public final boolean E(oo9 oo9Var) {
        l25 l25Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (chatAttachAlertPhotoLayout.C0()) {
            return false;
        }
        return (!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((l25Var = chatAttachAlertPhotoLayout.o1) != null && l25Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30;
    }

    @Override // wn9
    public final String F(int i) {
        t17 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (arrayList.isEmpty()) {
                    l25 l25Var = chatAttachAlertPhotoLayout.o1;
                    if (l25Var != null) {
                        o25[] o25VarArr = l25Var.e;
                        if (o25VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.a(o25VarArr[0]);
                        }
                    }
                } else {
                    N = (t17) arrayList.get(0);
                }
            } else {
                l25 l25Var2 = chatAttachAlertPhotoLayout.o1;
                if (l25Var2 != null) {
                    o25[] o25VarArr2 = l25Var2.e;
                    if (o25VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.a(o25VarArr2[o25VarArr2.length - 1]);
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
        return qo6.e0(j, true);
    }

    @Override // wn9
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * r2)) - (oo9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = oo9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // wn9
    public final float H(oo9 oo9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (oo9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            if (RecyclerView.U(oo9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / i) * i2) - r4.getTop()) / ((ceil * i2) - (oo9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // wn9
    public final void J(oo9 oo9Var) {
        t17 t17Var;
        this.w = false;
        int childCount = oo9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = oo9Var.getChildAt(i);
            if (childAt instanceof uo8) {
                uo8 uo8Var = (uo8) childAt;
                if (uo8Var.s && (t17Var = uo8Var.N) != null) {
                    t17Var.j(uo8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // wn9
    public final void K() {
        this.w = true;
    }

    public final void L(uo8 uo8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this != chatAttachAlertPhotoLayout.V || chatAttachAlertPhotoLayout.C0() || (O != 0 && O != chatAttachAlertPhotoLayout.a1 - 1)) {
            uo8Var.setClipToOutline(false);
            uo8Var.setOutlineProvider(null);
        } else {
            uo8Var.setOutlineProvider(this.x);
            uo8Var.setClipToOutline(true);
            uo8Var.invalidateOutline();
        }
    }

    public final yn9 M() {
        uo8 uo8Var = new uo8(this.c, this.y.c);
        uo8Var.setFastScrollDelegate(new ue1((Object) this, (byte) 19));
        uo8Var.setDelegate(new a31((Object) this, (Object) uo8Var, (byte) 26));
        return new yn9(uo8Var);
    }

    public final t17 N(int i) {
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

    @Override // to9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == g92Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == g92Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            l25 l25Var = chatAttachAlertPhotoLayout.o1;
            if (l25Var != null) {
                i += l25Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == g92Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == g92Var) {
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
                if (this == g92Var || i != this.n - 1) {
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
        if (this == g92Var) {
        }
        if (!z) {
        }
    }

    @Override // to9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.W.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) && chatAttachAlertPhotoLayout.K0) ? 4 : 0);
        }
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((oo8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((n25) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                    return;
                }
                return;
            } else {
                po8 po8Var = (po8) view;
                po8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                po8Var.setType((z && chatAttachAlertPhotoLayout.j1 && i == 0) ? 0 : 1);
                return;
            }
        }
        int Q = Q(i);
        uo8 uo8Var = (uo8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            uo8Var.f();
        } else {
            uo8Var.setIsVertical(chatAttachAlertPhotoLayout.O.o);
        }
        if (t42Var.c2 != 0 || t42Var.f2 || t42Var.L0) {
            uo8Var.getCheckBox().setVisibility(8);
        } else {
            uo8Var.getCheckBox().setVisibility(0);
        }
        t17 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i3 = x0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        uo8Var.h(x0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, Q == b() - 1, t42Var != null && t42Var.r1);
        if ((t42Var.n1 instanceof rx1) && t42Var.a3) {
            uo8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            uo8Var.e(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            uo8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.M0 || x0.b) {
            uo8Var.setAlpha(1.0f);
        } else {
            uo8Var.setAlpha(0.3f);
        }
        uo8Var.setUnderColor(t42Var.i4);
        uo8Var.getImageView().setTag(Integer.valueOf(Q));
        uo8Var.setTag(Integer.valueOf(Q));
        L(uo8Var, Q);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        krd krdVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return M();
            }
            yn9 yn9Var = (yn9) arrayList.get(0);
            arrayList.remove(0);
            return yn9Var;
        }
        Context context = this.c;
        if (i == 1) {
            oo8 oo8Var = new oo8(context);
            oo8Var.setFocusable(true);
            oo8Var.a = an.M(0.0f);
            return new yn9(oo8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new yn9(new wb(b, context, this));
        }
        if (i == 4) {
            t42Var.getClass();
            return new yn9(new f92(context));
        }
        if (i == 5) {
            return new yn9(new View(context));
        }
        if (i == 7) {
            n25 n25Var = new n25(context, t42Var.Q2);
            n25Var.setLayoutParams(new bp9(-1, an.M(400.0f)));
            n25Var.setGravity(17);
            n25Var.isClickable();
            n25Var.b.setOnClickListener(new pk3(new d82(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
            n25Var.a.setOnClickListener(new pk3(new d82(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
            byte b2 = 18;
            n25Var.c.setOnClickListener(new qk3(n25Var, new yi2(this, b2), b2));
            return new yn9(n25Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            boolean z = ChatAttachAlertPhotoLayout.T1;
            frameLayout.setLayoutParams(new bp9(-1, an.M(56.0f)));
            z71 z71Var = new z71(krdVar, context, true);
            z71Var.setUseWrapContent(true);
            z71Var.f();
            z71Var.setPadding(an.M(28.0f), 0, an.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new hr2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qo6.M0(2131750361, null));
            z71Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(z71Var, tzg.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new yn9(frameLayout);
        }
        po8 po8Var = new po8(context);
        ImageView imageView = new ImageView(context);
        po8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = ord.U9;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView, i2, krdVar, mode);
        po8Var.addView(imageView, tzg.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        po8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        qsd.s(imageView2, ord.V9, krdVar, mode);
        po8Var.addView(imageView2, tzg.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        po8Var.c = textView;
        qsd.X(textView, ord.W9, krdVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        po8Var.addView(textView, tzg.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        po8Var.d = an.M(80.0f);
        return new yn9(po8Var);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        if (pp9Var.a instanceof oo8) {
            this.y.i0.m();
        }
    }
}
