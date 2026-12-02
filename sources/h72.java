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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class h72 extends ub9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final /* synthetic */ ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final am0 w = new am0(this, 5);

    public h72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // ub9
    public final boolean E(mc9 mc9Var) {
        bw4 bw4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        return (!isEmpty || ((bw4Var = chatAttachAlertPhotoLayout.f1) != null && bw4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30;
    }

    @Override // ub9
    public final String F(int i) {
        ls6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (arrayList.isEmpty()) {
                    bw4 bw4Var = chatAttachAlertPhotoLayout.f1;
                    if (bw4Var != null) {
                        ew4[] ew4VarArr = bw4Var.e;
                        if (ew4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.a(ew4VarArr[0]);
                        }
                    }
                } else {
                    M = (ls6) arrayList.get(0);
                }
            } else {
                bw4 bw4Var2 = chatAttachAlertPhotoLayout.f1;
                if (bw4Var2 != null) {
                    ew4[] ew4VarArr2 = bw4Var2.e;
                    if (ew4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.a(ew4VarArr2[ew4VarArr2.length - 1]);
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
        return pf6.e0(j, true);
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * r3)) - (mc9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = mc9Var.getPaddingTop() + ((int) (ceil % measuredHeight)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // ub9
    public final float H(mc9 mc9Var) {
        byte b = this.x.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (mc9Var.getChildCount() != 0) {
            int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
            if (RecyclerView.S(mc9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / b) * measuredHeight) - r2.getTop()) / ((ceil * measuredHeight) - (mc9Var.getMeasuredHeight() - r0.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // ub9
    public final void J(mc9 mc9Var) {
        ls6 ls6Var;
        this.s = false;
        int childCount = mc9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mc9Var.getChildAt(i);
            if (childAt instanceof dd8) {
                dd8 dd8Var = (dd8) childAt;
                if (dd8Var.s && (ls6Var = dd8Var.I) != null) {
                    ls6Var.j(dd8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // ub9
    public final void K() {
        this.s = true;
    }

    public final wb9 L() {
        dd8 dd8Var = new dd8(this.c, this.x.c);
        dd8Var.setFastScrollDelegate(new re1((Object) this, (byte) 18));
        dd8Var.setDelegate(new f11((Object) this, (Object) dd8Var, (byte) 26));
        return new wb9(dd8Var);
    }

    public final ls6 M(int i) {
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

    @Override // sc9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        h72 h72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == h72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == h72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            bw4 bw4Var = chatAttachAlertPhotoLayout.f1;
            if (bw4Var != null) {
                i += bw4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        h72 h72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == h72Var) {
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
                if (this == h72Var || i != this.n - 1) {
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
        if (this == h72Var) {
        }
        if (!z) {
        }
    }

    @Override // sc9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            chatAttachAlertPhotoLayout.T.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) && chatAttachAlertPhotoLayout.H0) ? 4 : 0);
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        h72 h72Var = chatAttachAlertPhotoLayout.S;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((xc8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((dw4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                    return;
                }
                return;
            } else {
                yc8 yc8Var = (yc8) view;
                yc8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                yc8Var.setType((z && chatAttachAlertPhotoLayout.a1 && i == 0) ? 0 : 1);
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
        dd8 dd8Var = (dd8) view;
        if (this == h72Var) {
            dd8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            dd8Var.setIsVertical(chatAttachAlertPhotoLayout.L.o);
        }
        if (w22Var.Z1 != 0 || w22Var.c2 || w22Var.I0) {
            dd8Var.getCheckBox().setVisibility(8);
        } else {
            dd8Var.getCheckBox().setVisibility(0);
        }
        ls6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 == null) {
            return;
        }
        int i3 = t0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        dd8Var.e(t0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, i == b() - 1, w22Var != null && w22Var.o1);
        if ((w22Var.k1 instanceof bw1) && w22Var.X2) {
            dd8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            dd8Var.c(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            dd8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.J0 || t0.b) {
            dd8Var.setAlpha(1.0f);
        } else {
            dd8Var.setAlpha(0.3f);
        }
        dd8Var.setUnderColor(w22Var.f4);
        dd8Var.getImageView().setTag(Integer.valueOf(i));
        dd8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this != h72Var || (N != 0 && N != chatAttachAlertPhotoLayout.Y0 - 1)) {
            dd8Var.setClipToOutline(false);
            dd8Var.setOutlineProvider(null);
        } else {
            dd8Var.setOutlineProvider(this.w);
            dd8Var.setClipToOutline(true);
            dd8Var.invalidateOutline();
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        stb stbVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return L();
            }
            wb9 wb9Var = (wb9) arrayList.get(0);
            arrayList.remove(0);
            return wb9Var;
        }
        Context context = this.c;
        if (i == 1) {
            xc8 xc8Var = new xc8(context);
            xc8Var.setFocusable(true);
            xc8Var.a = ol.M(0.0f);
            return new wb9(xc8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new wb9(new tb(b, context, this));
        }
        if (i == 4) {
            w22Var.getClass();
            return new wb9(new g72(this, context));
        }
        if (i == 5) {
            return new wb9(new View(context));
        }
        byte b2 = 17;
        if (i == 7) {
            dw4 dw4Var = new dw4(context, w22Var.N2);
            dw4Var.setLayoutParams(new bd9(-1, ol.M(400.0f)));
            dw4Var.setGravity(17);
            dw4Var.isClickable();
            dw4Var.b.setOnClickListener(new kj3(new f62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 21));
            dw4Var.a.setOnClickListener(new kj3(new f62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 22));
            dw4Var.c.setOnClickListener(new ig3(dw4Var, new jg2(this, (byte) 18), b2));
            return new wb9(dw4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new bd9(-1, ol.M(56.0f)));
            a61 a61Var = new a61(stbVar, context, true);
            a61Var.setUseWrapContent(true);
            a61Var.f();
            a61Var.setPadding(ol.M(28.0f), 0, ol.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new mo2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) pf6.M0(2131750434, null));
            a61Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(a61Var, tye.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new wb9(frameLayout);
        }
        yc8 yc8Var = new yc8(context);
        ImageView imageView = new ImageView(context);
        yc8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = xtb.aa;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView, i2, stbVar, mode);
        yc8Var.addView(imageView, tye.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        yc8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        vub.s(imageView2, xtb.ba, stbVar, mode);
        yc8Var.addView(imageView2, tye.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        yc8Var.c = textView;
        vub.X(textView, xtb.ca, stbVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        yc8Var.addView(textView, tye.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        yc8Var.d = ol.M(80.0f);
        return new wb9(yc8Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        if (pd9Var.a instanceof xc8) {
            this.x.f0.j();
        }
    }
}
