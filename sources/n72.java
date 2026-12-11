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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n72 extends ge9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final /* synthetic */ ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final lm0 w = new lm0(this, 5);

    public n72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // ge9
    public final boolean E(ye9 ye9Var) {
        sw4 sw4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        return (!isEmpty || ((sw4Var = chatAttachAlertPhotoLayout.f1) != null && sw4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30;
    }

    @Override // ge9
    public final String F(int i) {
        vt6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (arrayList.isEmpty()) {
                    sw4 sw4Var = chatAttachAlertPhotoLayout.f1;
                    if (sw4Var != null) {
                        vw4[] vw4VarArr = sw4Var.e;
                        if (vw4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.M(vw4VarArr[0]);
                        }
                    }
                } else {
                    M = (vt6) arrayList.get(0);
                }
            } else {
                sw4 sw4Var2 = chatAttachAlertPhotoLayout.f1;
                if (sw4Var2 != null) {
                    vw4[] vw4VarArr2 = sw4Var2.e;
                    if (vw4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.M(vw4VarArr2[vw4VarArr2.length - 1]);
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
        return jh6.e0(j, true);
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * r3)) - (ye9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = ye9Var.getPaddingTop() + ((int) (ceil % measuredHeight)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // ge9
    public final float H(ye9 ye9Var) {
        byte b = this.x.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (ye9Var.getChildCount() != 0) {
            int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
            if (RecyclerView.S(ye9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / b) * measuredHeight) - r2.getTop()) / ((ceil * measuredHeight) - (ye9Var.getMeasuredHeight() - r0.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // ge9
    public final void J(ye9 ye9Var) {
        vt6 vt6Var;
        this.s = false;
        int childCount = ye9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ye9Var.getChildAt(i);
            if (childAt instanceof of8) {
                of8 of8Var = (of8) childAt;
                if (of8Var.s && (vt6Var = of8Var.I) != null) {
                    vt6Var.j(of8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // ge9
    public final void K() {
        this.s = true;
    }

    public final ie9 L() {
        of8 of8Var = new of8(this.c, this.x.c);
        of8Var.setFastScrollDelegate(new bf1((Object) this, (byte) 18));
        of8Var.setDelegate(new q11((Object) this, (Object) of8Var, (byte) 26));
        return new ie9(of8Var);
    }

    public final vt6 M(int i) {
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

    @Override // df9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == n72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == n72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            sw4 sw4Var = chatAttachAlertPhotoLayout.f1;
            if (sw4Var != null) {
                i += sw4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
            this.f = true;
            i++;
        }
        if (this == n72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == n72Var) {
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
                if (this == n72Var || i != this.n - 1) {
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
        if (this == n72Var) {
        }
        if (!z) {
        }
    }

    @Override // df9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            chatAttachAlertPhotoLayout.T.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) && chatAttachAlertPhotoLayout.H0) ? 4 : 0);
        }
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((if8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((uw4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                    return;
                }
                return;
            } else {
                jf8 jf8Var = (jf8) view;
                jf8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                jf8Var.setType((z && chatAttachAlertPhotoLayout.a1 && i == 0) ? 0 : 1);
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
        of8 of8Var = (of8) view;
        if (this == n72Var) {
            of8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            of8Var.setIsVertical(chatAttachAlertPhotoLayout.L.o);
        }
        if (b32Var.Z1 != 0 || b32Var.c2 || b32Var.I0) {
            of8Var.getCheckBox().setVisibility(8);
        } else {
            of8Var.getCheckBox().setVisibility(0);
        }
        vt6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 == null) {
            return;
        }
        int i3 = t0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        of8Var.e(t0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, i == b() - 1, b32Var != null && b32Var.o1);
        if ((b32Var.k1 instanceof hw1) && b32Var.X2) {
            of8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            of8Var.c(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            of8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.J0 || t0.b) {
            of8Var.setAlpha(1.0f);
        } else {
            of8Var.setAlpha(0.3f);
        }
        of8Var.setUnderColor(b32Var.f4);
        of8Var.getImageView().setTag(Integer.valueOf(i));
        of8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this != n72Var || (N != 0 && N != chatAttachAlertPhotoLayout.Y0 - 1)) {
            of8Var.setClipToOutline(false);
            of8Var.setOutlineProvider(null);
        } else {
            of8Var.setOutlineProvider(this.w);
            of8Var.setClipToOutline(true);
            of8Var.invalidateOutline();
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        ewb ewbVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return L();
            }
            ie9 ie9Var = (ie9) arrayList.get(0);
            arrayList.remove(0);
            return ie9Var;
        }
        Context context = this.c;
        if (i == 1) {
            if8 if8Var = new if8(context);
            if8Var.setFocusable(true);
            if8Var.a = am.M(0.0f);
            return new ie9(if8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new ie9(new vb(b, context, this));
        }
        if (i == 4) {
            b32Var.getClass();
            return new ie9(new m72(this, context));
        }
        if (i == 5) {
            return new ie9(new View(context));
        }
        if (i == 7) {
            uw4 uw4Var = new uw4(context, b32Var.N2);
            uw4Var.setLayoutParams(new lf9(-1, am.M(400.0f)));
            uw4Var.setGravity(17);
            uw4Var.isClickable();
            uw4Var.b.setOnClickListener(new jh3(new l62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 22));
            uw4Var.a.setOnClickListener(new jh3(new l62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 23));
            byte b2 = 18;
            uw4Var.c.setOnClickListener(new sg3(uw4Var, new rg2(this, b2), b2));
            return new ie9(uw4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new lf9(-1, am.M(56.0f)));
            l61 l61Var = new l61(ewbVar, context, true);
            l61Var.setUseWrapContent(true);
            l61Var.f();
            l61Var.setPadding(am.M(28.0f), 0, am.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new wo2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) jh6.M0(2131750436, null));
            l61Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(l61Var, b1f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new ie9(frameLayout);
        }
        jf8 jf8Var = new jf8(context);
        ImageView imageView = new ImageView(context);
        jf8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = jwb.aa;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i2, ewbVar, mode);
        jf8Var.addView(imageView, b1f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        jf8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        hxb.s(imageView2, jwb.ba, ewbVar, mode);
        jf8Var.addView(imageView2, b1f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        jf8Var.c = textView;
        hxb.X(textView, jwb.ca, ewbVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        jf8Var.addView(textView, b1f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        jf8Var.d = am.M(80.0f);
        return new ie9(jf8Var);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        if (zf9Var.a instanceof if8) {
            this.x.f0.j();
        }
    }
}
