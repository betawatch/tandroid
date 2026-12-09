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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q72 extends pe9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final /* synthetic */ ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final km0 w = new km0(this, 5);

    public q72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // pe9
    public final boolean E(hf9 hf9Var) {
        uw4 uw4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        return (!isEmpty || ((uw4Var = chatAttachAlertPhotoLayout.f1) != null && uw4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30;
    }

    @Override // pe9
    public final String F(int i) {
        hu6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (arrayList.isEmpty()) {
                    uw4 uw4Var = chatAttachAlertPhotoLayout.f1;
                    if (uw4Var != null) {
                        xw4[] xw4VarArr = uw4Var.e;
                        if (xw4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.S(xw4VarArr[0]);
                        }
                    }
                } else {
                    M = (hu6) arrayList.get(0);
                }
            } else {
                uw4 uw4Var2 = chatAttachAlertPhotoLayout.f1;
                if (uw4Var2 != null) {
                    xw4[] xw4VarArr2 = uw4Var2.e;
                    if (xw4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.S(xw4VarArr2[xw4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (M == null) {
            return "";
        }
        long j = M.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return kh6.e0(j, true);
    }

    @Override // pe9
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * r3)) - (hf9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = hf9Var.getPaddingTop() + ((int) (ceil % measuredHeight)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // pe9
    public final float H(hf9 hf9Var) {
        byte b = this.x.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (hf9Var.getChildCount() != 0) {
            int measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
            if (RecyclerView.S(hf9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / b) * measuredHeight) - r2.getTop()) / ((ceil * measuredHeight) - (hf9Var.getMeasuredHeight() - r0.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // pe9
    public final void J(hf9 hf9Var) {
        hu6 hu6Var;
        this.s = false;
        int childCount = hf9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = hf9Var.getChildAt(i);
            if (childAt instanceof xf8) {
                xf8 xf8Var = (xf8) childAt;
                if (xf8Var.s && (hu6Var = xf8Var.I) != null) {
                    hu6Var.j(xf8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // pe9
    public final void K() {
        this.s = true;
    }

    public final re9 L() {
        xf8 xf8Var = new xf8(this.c, this.x.c);
        xf8Var.setFastScrollDelegate(new cf1((Object) this, (byte) 18));
        xf8Var.setDelegate(new q11((Object) this, (Object) xf8Var, (byte) 26));
        return new re9(xf8Var);
    }

    public final hu6 M(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (z && i > chatAttachAlertPhotoLayout.Y0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.J1;
        return chatAttachAlertPhotoLayout.t0(i);
    }

    public final int N(int i) {
        boolean z = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (z && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && !chatAttachAlertPhotoLayout.a1) {
            i++;
        }
        return chatAttachAlertPhotoLayout.v1 ? i + 1 : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object[] O() {
        Object obj;
        int b = b();
        Object[] objArr = new Object[b];
        int i = 0;
        while (i < b) {
            int d = d(i);
            if (d == 0) {
                boolean z = this.f;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
                int i2 = (!z || i <= chatAttachAlertPhotoLayout.Y0) ? i : i - 1;
                if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                    i2--;
                }
                if (chatAttachAlertPhotoLayout.v1) {
                    i2--;
                }
                if (i2 >= 0) {
                    ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                    if (i2 < arrayList.size()) {
                        obj = arrayList.get(i2);
                        if (obj == null) {
                            obj = Integer.valueOf((-1) - d);
                        }
                        objArr[i] = obj;
                        i++;
                    }
                }
                if (chatAttachAlertPhotoLayout.f1 != null) {
                    ArrayList arrayList2 = ChatAttachAlertPhotoLayout.K1;
                    if (i2 >= arrayList2.size()) {
                        int size = i2 - arrayList2.size();
                        Object[] objArr2 = chatAttachAlertPhotoLayout.f1.e;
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

    @Override // mf9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        q72 q72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == q72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == q72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            uw4 uw4Var = chatAttachAlertPhotoLayout.f1;
            if (uw4Var != null) {
                i += uw4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
            this.f = true;
            i++;
        }
        if (this == q72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        q72 q72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == q72Var) {
            return i == 0 ? 7 : 2;
        }
        boolean z2 = this.d;
        if (z2 && i == 0 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            return chatAttachAlertPhotoLayout.a1 ? 8 : 1;
        }
        if (this.f) {
            byte b = chatAttachAlertPhotoLayout.Y0;
            if (i == b) {
                return 5;
            }
            if (i > b) {
                i2 = i - 1;
                if (z2) {
                    i2--;
                }
                if (!chatAttachAlertPhotoLayout.v1 && i2 == 0) {
                    return 4;
                }
                if (this == q72Var || i != this.n - 1) {
                    return !z ? 3 : 0;
                }
                return 2;
            }
        }
        i2 = i;
        if (z2) {
        }
        if (!chatAttachAlertPhotoLayout.v1) {
        }
        if (this == q72Var) {
        }
        if (!z) {
        }
    }

    @Override // mf9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            chatAttachAlertPhotoLayout.T.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) && chatAttachAlertPhotoLayout.H0) ? 4 : 0);
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        q72 q72Var = chatAttachAlertPhotoLayout.S;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((rf8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((ww4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                    return;
                }
                return;
            } else {
                sf8 sf8Var = (sf8) view;
                sf8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                sf8Var.setType((z && chatAttachAlertPhotoLayout.a1 && i == 0) ? 0 : 1);
                return;
            }
        }
        if (this.f && i > chatAttachAlertPhotoLayout.Y0) {
            i--;
        }
        if (z && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            i--;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i--;
        }
        xf8 xf8Var = (xf8) view;
        if (this == q72Var) {
            xf8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            xf8Var.setIsVertical(chatAttachAlertPhotoLayout.L.o);
        }
        if (f32Var.Z1 != 0 || f32Var.c2 || f32Var.I0) {
            xf8Var.getCheckBox().setVisibility(8);
        } else {
            xf8Var.getCheckBox().setVisibility(0);
        }
        hu6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 == null) {
            return;
        }
        int i3 = t0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        xf8Var.e(t0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, i == b() - 1, f32Var != null && f32Var.o1);
        if ((f32Var.k1 instanceof kw1) && f32Var.X2) {
            xf8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            xf8Var.c(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            xf8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.J0 || t0.b) {
            xf8Var.setAlpha(1.0f);
        } else {
            xf8Var.setAlpha(0.3f);
        }
        xf8Var.setUnderColor(f32Var.f4);
        xf8Var.getImageView().setTag(Integer.valueOf(i));
        xf8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this != q72Var || (N != 0 && N != chatAttachAlertPhotoLayout.Y0 - 1)) {
            xf8Var.setClipToOutline(false);
            xf8Var.setOutlineProvider(null);
        } else {
            xf8Var.setOutlineProvider(this.w);
            xf8Var.setClipToOutline(true);
            xf8Var.invalidateOutline();
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        iwb iwbVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return L();
            }
            re9 re9Var = (re9) arrayList.get(0);
            arrayList.remove(0);
            return re9Var;
        }
        Context context = this.c;
        if (i == 1) {
            rf8 rf8Var = new rf8(context);
            rf8Var.setFocusable(true);
            rf8Var.a = bm.M(0.0f);
            return new re9(rf8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new re9(new wb(b, context, this));
        }
        if (i == 4) {
            f32Var.getClass();
            return new re9(new p72(this, context));
        }
        if (i == 5) {
            return new re9(new View(context));
        }
        if (i == 7) {
            ww4 ww4Var = new ww4(context, f32Var.N2);
            ww4Var.setLayoutParams(new uf9(-1, bm.M(400.0f)));
            ww4Var.setGravity(17);
            ww4Var.isClickable();
            ww4Var.b.setOnClickListener(new kh3(new o62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 22));
            ww4Var.a.setOnClickListener(new kh3(new o62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 23));
            byte b2 = 18;
            ww4Var.c.setOnClickListener(new tg3(ww4Var, new sg2(this, b2), b2));
            return new re9(ww4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new uf9(-1, bm.M(56.0f)));
            l61 l61Var = new l61(iwbVar, context, true);
            l61Var.setUseWrapContent(true);
            l61Var.f();
            l61Var.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new wo2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) kh6.M0(2131750435, null));
            l61Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(l61Var, k1f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new re9(frameLayout);
        }
        sf8 sf8Var = new sf8(context);
        ImageView imageView = new ImageView(context);
        sf8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = nwb.aa;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView, i2, iwbVar, mode);
        sf8Var.addView(imageView, k1f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        sf8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        lxb.s(imageView2, nwb.ba, iwbVar, mode);
        sf8Var.addView(imageView2, k1f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        sf8Var.c = textView;
        lxb.X(textView, nwb.ca, iwbVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        sf8Var.addView(textView, k1f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        sf8Var.d = bm.M(80.0f);
        return new re9(sf8Var);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        if (ig9Var.a instanceof rf8) {
            this.x.f0.j();
        }
    }
}
