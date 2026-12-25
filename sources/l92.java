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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l92 extends cn9 {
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
    public final bo0 x = new bo0(this, 5);

    public l92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override // cn9
    public final boolean E(un9 un9Var) {
        p25 p25Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (chatAttachAlertPhotoLayout.C0()) {
            return false;
        }
        return (!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((p25Var = chatAttachAlertPhotoLayout.o1) != null && p25Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30;
    }

    @Override // cn9
    public final String F(int i) {
        l17 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (arrayList.isEmpty()) {
                    p25 p25Var = chatAttachAlertPhotoLayout.o1;
                    if (p25Var != null) {
                        s25[] s25VarArr = p25Var.e;
                        if (s25VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.B(s25VarArr[0]);
                        }
                    }
                } else {
                    N = (l17) arrayList.get(0);
                }
            } else {
                p25 p25Var2 = chatAttachAlertPhotoLayout.o1;
                if (p25Var2 != null) {
                    s25[] s25VarArr2 = p25Var2.e;
                    if (s25VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.B(s25VarArr2[s25VarArr2.length - 1]);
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
        return uo6.e0(j, true);
    }

    @Override // cn9
    public final void G(un9 un9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * r2)) - (un9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = un9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // cn9
    public final float H(un9 un9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (un9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            if (RecyclerView.U(un9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / i) * i2) - r4.getTop()) / ((ceil * i2) - (un9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // cn9
    public final void J(un9 un9Var) {
        l17 l17Var;
        this.w = false;
        int childCount = un9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = un9Var.getChildAt(i);
            if (childAt instanceof yn8) {
                yn8 yn8Var = (yn8) childAt;
                if (yn8Var.s && (l17Var = yn8Var.N) != null) {
                    l17Var.j(yn8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // cn9
    public final void K() {
        this.w = true;
    }

    public final void L(yn8 yn8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this != chatAttachAlertPhotoLayout.V || chatAttachAlertPhotoLayout.C0() || (O != 0 && O != chatAttachAlertPhotoLayout.a1 - 1)) {
            yn8Var.setClipToOutline(false);
            yn8Var.setOutlineProvider(null);
        } else {
            yn8Var.setOutlineProvider(this.x);
            yn8Var.setClipToOutline(true);
            yn8Var.invalidateOutline();
        }
    }

    public final en9 M() {
        yn8 yn8Var = new yn8(this.c, this.y.c);
        yn8Var.setFastScrollDelegate(new ye1((Object) this, (byte) 19));
        yn8Var.setDelegate(new e31((Object) this, (Object) yn8Var, (byte) 26));
        return new en9(yn8Var);
    }

    public final l17 N(int i) {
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

    @Override // zn9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        l92 l92Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == l92Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == l92Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            p25 p25Var = chatAttachAlertPhotoLayout.o1;
            if (p25Var != null) {
                i += p25Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == l92Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        l92 l92Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == l92Var) {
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
                if (this == l92Var || i != this.n - 1) {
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
        if (this == l92Var) {
        }
        if (!z) {
        }
    }

    @Override // zn9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.W.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) && chatAttachAlertPhotoLayout.K0) ? 4 : 0);
        }
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((sn8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((r25) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                    return;
                }
                return;
            } else {
                tn8 tn8Var = (tn8) view;
                tn8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                tn8Var.setType((z && chatAttachAlertPhotoLayout.j1 && i == 0) ? 0 : 1);
                return;
            }
        }
        int Q = Q(i);
        yn8 yn8Var = (yn8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            yn8Var.f();
        } else {
            yn8Var.setIsVertical(chatAttachAlertPhotoLayout.O.o);
        }
        if (y42Var.c2 != 0 || y42Var.f2 || y42Var.L0) {
            yn8Var.getCheckBox().setVisibility(8);
        } else {
            yn8Var.getCheckBox().setVisibility(0);
        }
        l17 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i3 = x0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        yn8Var.h(x0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, Q == b() - 1, y42Var != null && y42Var.r1);
        if ((y42Var.n1 instanceof wx1) && y42Var.a3) {
            yn8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            yn8Var.e(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            yn8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.M0 || x0.b) {
            yn8Var.setAlpha(1.0f);
        } else {
            yn8Var.setAlpha(0.3f);
        }
        yn8Var.setUnderColor(y42Var.i4);
        yn8Var.getImageView().setTag(Integer.valueOf(Q));
        yn8Var.setTag(Integer.valueOf(Q));
        L(yn8Var, Q);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        z6c z6cVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return M();
            }
            en9 en9Var = (en9) arrayList.get(0);
            arrayList.remove(0);
            return en9Var;
        }
        Context context = this.c;
        if (i == 1) {
            sn8 sn8Var = new sn8(context);
            sn8Var.setFocusable(true);
            sn8Var.a = cn.M(0.0f);
            return new en9(sn8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new en9(new wb(b, context, this));
        }
        if (i == 4) {
            y42Var.getClass();
            return new en9(new k92(context));
        }
        if (i == 5) {
            return new en9(new View(context));
        }
        if (i == 7) {
            r25 r25Var = new r25(context, y42Var.Q2);
            r25Var.setLayoutParams(new ho9(-1, cn.M(400.0f)));
            r25Var.setGravity(17);
            r25Var.isClickable();
            r25Var.b.setOnClickListener(new vk3(new i82(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
            r25Var.a.setOnClickListener(new vk3(new i82(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
            byte b2 = 18;
            r25Var.c.setOnClickListener(new wk3(r25Var, new fj2(this, b2), b2));
            return new en9(r25Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            boolean z = ChatAttachAlertPhotoLayout.T1;
            frameLayout.setLayoutParams(new ho9(-1, cn.M(56.0f)));
            d81 d81Var = new d81(z6cVar, context, true);
            d81Var.setUseWrapContent(true);
            d81Var.f();
            d81Var.setPadding(cn.M(28.0f), 0, cn.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new nr2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) uo6.M0(2131750361, null));
            d81Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(d81Var, eff.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new en9(frameLayout);
        }
        tn8 tn8Var = new tn8(context);
        ImageView imageView = new ImageView(context);
        tn8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = d7c.U9;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView, i2, z6cVar, mode);
        tn8Var.addView(imageView, eff.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        tn8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        f8c.s(imageView2, d7c.V9, z6cVar, mode);
        tn8Var.addView(imageView2, eff.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        tn8Var.c = textView;
        f8c.X(textView, d7c.W9, z6cVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        tn8Var.addView(textView, eff.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        tn8Var.d = cn.M(80.0f);
        return new en9(tn8Var);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        if (vo9Var.a instanceof sn8) {
            this.y.i0.m();
        }
    }
}
