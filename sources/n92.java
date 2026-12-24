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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n92 extends co9 {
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
    public final co0 x = new co0(this, 5);

    public n92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // co9
    public final boolean E(uo9 uo9Var) {
        r25 r25Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (chatAttachAlertPhotoLayout.C0()) {
            return false;
        }
        return (!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((r25Var = chatAttachAlertPhotoLayout.o1) != null && r25Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30;
    }

    @Override // co9
    public final String F(int i) {
        a27 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (arrayList.isEmpty()) {
                    r25 r25Var = chatAttachAlertPhotoLayout.o1;
                    if (r25Var != null) {
                        u25[] u25VarArr = r25Var.e;
                        if (u25VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.B(u25VarArr[0]);
                        }
                    }
                } else {
                    N = (a27) arrayList.get(0);
                }
            } else {
                r25 r25Var2 = chatAttachAlertPhotoLayout.o1;
                if (r25Var2 != null) {
                    u25[] u25VarArr2 = r25Var2.e;
                    if (u25VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.B(u25VarArr2[u25VarArr2.length - 1]);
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
        return xo6.e0(j, true);
    }

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * r2)) - (uo9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = uo9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // co9
    public final float H(uo9 uo9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (uo9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            if (RecyclerView.U(uo9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / i) * i2) - r4.getTop()) / ((ceil * i2) - (uo9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // co9
    public final void J(uo9 uo9Var) {
        a27 a27Var;
        this.w = false;
        int childCount = uo9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = uo9Var.getChildAt(i);
            if (childAt instanceof yo8) {
                yo8 yo8Var = (yo8) childAt;
                if (yo8Var.s && (a27Var = yo8Var.N) != null) {
                    a27Var.j(yo8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // co9
    public final void K() {
        this.w = true;
    }

    public final void L(yo8 yo8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this != chatAttachAlertPhotoLayout.V || chatAttachAlertPhotoLayout.C0() || (O != 0 && O != chatAttachAlertPhotoLayout.a1 - 1)) {
            yo8Var.setClipToOutline(false);
            yo8Var.setOutlineProvider(null);
        } else {
            yo8Var.setOutlineProvider(this.x);
            yo8Var.setClipToOutline(true);
            yo8Var.invalidateOutline();
        }
    }

    public final eo9 M() {
        yo8 yo8Var = new yo8(this.c, this.y.c);
        yo8Var.setFastScrollDelegate(new af1((Object) this, (byte) 19));
        yo8Var.setDelegate(new g31((Object) this, (Object) yo8Var, (byte) 26));
        return new eo9(yo8Var);
    }

    public final a27 N(int i) {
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

    @Override // zo9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        n92 n92Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == n92Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == n92Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            r25 r25Var = chatAttachAlertPhotoLayout.o1;
            if (r25Var != null) {
                i += r25Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == n92Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        n92 n92Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == n92Var) {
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
                if (this == n92Var || i != this.n - 1) {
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
        if (this == n92Var) {
        }
        if (!z) {
        }
    }

    @Override // zo9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.W.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) && chatAttachAlertPhotoLayout.K0) ? 4 : 0);
        }
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((so8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((t25) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                    return;
                }
                return;
            } else {
                to8 to8Var = (to8) view;
                to8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                to8Var.setType((z && chatAttachAlertPhotoLayout.j1 && i == 0) ? 0 : 1);
                return;
            }
        }
        int Q = Q(i);
        yo8 yo8Var = (yo8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            yo8Var.f();
        } else {
            yo8Var.setIsVertical(chatAttachAlertPhotoLayout.O.o);
        }
        if (a52Var.c2 != 0 || a52Var.f2 || a52Var.L0) {
            yo8Var.getCheckBox().setVisibility(8);
        } else {
            yo8Var.getCheckBox().setVisibility(0);
        }
        a27 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i3 = x0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        yo8Var.h(x0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, Q == b() - 1, a52Var != null && a52Var.r1);
        if ((a52Var.n1 instanceof yx1) && a52Var.a3) {
            yo8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            yo8Var.e(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            yo8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.M0 || x0.b) {
            yo8Var.setAlpha(1.0f);
        } else {
            yo8Var.setAlpha(0.3f);
        }
        yo8Var.setUnderColor(a52Var.i4);
        yo8Var.getImageView().setTag(Integer.valueOf(Q));
        yo8Var.setTag(Integer.valueOf(Q));
        L(yo8Var, Q);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        h8c h8cVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return M();
            }
            eo9 eo9Var = (eo9) arrayList.get(0);
            arrayList.remove(0);
            return eo9Var;
        }
        Context context = this.c;
        if (i == 1) {
            so8 so8Var = new so8(context);
            so8Var.setFocusable(true);
            so8Var.a = cn.M(0.0f);
            return new eo9(so8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new eo9(new wb(b, context, this));
        }
        if (i == 4) {
            a52Var.getClass();
            return new eo9(new m92(context));
        }
        if (i == 5) {
            return new eo9(new View(context));
        }
        if (i == 7) {
            t25 t25Var = new t25(context, a52Var.Q2);
            t25Var.setLayoutParams(new hp9(-1, cn.M(400.0f)));
            t25Var.setGravity(17);
            t25Var.isClickable();
            t25Var.b.setOnClickListener(new xk3(new k82(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
            t25Var.a.setOnClickListener(new xk3(new k82(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
            byte b2 = 18;
            t25Var.c.setOnClickListener(new yk3(t25Var, new hj2(this, b2), b2));
            return new eo9(t25Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            boolean z = ChatAttachAlertPhotoLayout.T1;
            frameLayout.setLayoutParams(new hp9(-1, cn.M(56.0f)));
            f81 f81Var = new f81(h8cVar, context, true);
            f81Var.setUseWrapContent(true);
            f81Var.f();
            f81Var.setPadding(cn.M(28.0f), 0, cn.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new pr2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) xo6.M0(2131750362, null));
            f81Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(f81Var, mgf.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new eo9(frameLayout);
        }
        to8 to8Var = new to8(context);
        ImageView imageView = new ImageView(context);
        to8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = l8c.U9;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i2, h8cVar, mode);
        to8Var.addView(imageView, mgf.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        to8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        n9c.s(imageView2, l8c.V9, h8cVar, mode);
        to8Var.addView(imageView2, mgf.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        to8Var.c = textView;
        n9c.X(textView, l8c.W9, h8cVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        to8Var.addView(textView, mgf.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        to8Var.d = cn.M(80.0f);
        return new eo9(to8Var);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        if (vp9Var.a instanceof so8) {
            this.y.i0.m();
        }
    }
}
