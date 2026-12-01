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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u62 extends cb9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final /* synthetic */ ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final ol0 w = new ol0(this, 5);

    public u62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // cb9
    public final boolean E(ub9 ub9Var) {
        hv4 hv4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        return (!isEmpty || ((hv4Var = chatAttachAlertPhotoLayout.f1) != null && hv4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30;
    }

    @Override // cb9
    public final String F(int i) {
        rr6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (arrayList.isEmpty()) {
                    hv4 hv4Var = chatAttachAlertPhotoLayout.f1;
                    if (hv4Var != null) {
                        kv4[] kv4VarArr = hv4Var.e;
                        if (kv4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.B(kv4VarArr[0]);
                        }
                    }
                } else {
                    M = (rr6) arrayList.get(0);
                }
            } else {
                hv4 hv4Var2 = chatAttachAlertPhotoLayout.f1;
                if (hv4Var2 != null) {
                    kv4[] kv4VarArr2 = hv4Var2.e;
                    if (kv4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.B(kv4VarArr2[kv4VarArr2.length - 1]);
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
        return ue6.e0(j, true);
    }

    @Override // cb9
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * r3)) - (ub9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = ub9Var.getPaddingTop() + ((int) (ceil % measuredHeight)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // cb9
    public final float H(ub9 ub9Var) {
        byte b = this.x.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (ub9Var.getChildCount() != 0) {
            int measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
            if (RecyclerView.S(ub9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / b) * measuredHeight) - r2.getTop()) / ((ceil * measuredHeight) - (ub9Var.getMeasuredHeight() - r0.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // cb9
    public final void J(ub9 ub9Var) {
        rr6 rr6Var;
        this.s = false;
        int childCount = ub9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ub9Var.getChildAt(i);
            if (childAt instanceof nc8) {
                nc8 nc8Var = (nc8) childAt;
                if (nc8Var.s && (rr6Var = nc8Var.I) != null) {
                    rr6Var.j(nc8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // cb9
    public final void K() {
        this.s = true;
    }

    public final eb9 L() {
        nc8 nc8Var = new nc8(this.c, this.x.c);
        nc8Var.setFastScrollDelegate(new fe1((Object) this, (byte) 18));
        nc8Var.setDelegate(new t01((Object) this, (Object) nc8Var, (byte) 26));
        return new eb9(nc8Var);
    }

    public final rr6 M(int i) {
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

    @Override // cc9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        u62 u62Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == u62Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == u62Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            hv4 hv4Var = chatAttachAlertPhotoLayout.f1;
            if (hv4Var != null) {
                i += hv4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
            this.f = true;
            i++;
        }
        if (this == u62Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        u62 u62Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == u62Var) {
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
                if (this == u62Var || i != this.n - 1) {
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
        if (this == u62Var) {
        }
        if (!z) {
        }
    }

    @Override // cc9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            chatAttachAlertPhotoLayout.T.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) && chatAttachAlertPhotoLayout.H0) ? 4 : 0);
        }
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        u62 u62Var = chatAttachAlertPhotoLayout.S;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((hc8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((jv4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                    return;
                }
                return;
            } else {
                ic8 ic8Var = (ic8) view;
                ic8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                ic8Var.setType((z && chatAttachAlertPhotoLayout.a1 && i == 0) ? 0 : 1);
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
        nc8 nc8Var = (nc8) view;
        if (this == u62Var) {
            nc8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            nc8Var.setIsVertical(chatAttachAlertPhotoLayout.L.o);
        }
        if (j22Var.Z1 != 0 || j22Var.c2 || j22Var.I0) {
            nc8Var.getCheckBox().setVisibility(8);
        } else {
            nc8Var.getCheckBox().setVisibility(0);
        }
        rr6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 == null) {
            return;
        }
        int i3 = t0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        nc8Var.e(t0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, i == b() - 1, j22Var != null && j22Var.o1);
        if ((j22Var.k1 instanceof ov1) && j22Var.X2) {
            nc8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            nc8Var.c(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            nc8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.J0 || t0.b) {
            nc8Var.setAlpha(1.0f);
        } else {
            nc8Var.setAlpha(0.3f);
        }
        nc8Var.setUnderColor(j22Var.f4);
        nc8Var.getImageView().setTag(Integer.valueOf(i));
        nc8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this != u62Var || (N != 0 && N != chatAttachAlertPhotoLayout.Y0 - 1)) {
            nc8Var.setClipToOutline(false);
            nc8Var.setOutlineProvider(null);
        } else {
            nc8Var.setOutlineProvider(this.w);
            nc8Var.setClipToOutline(true);
            nc8Var.invalidateOutline();
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        atb atbVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return L();
            }
            eb9 eb9Var = (eb9) arrayList.get(0);
            arrayList.remove(0);
            return eb9Var;
        }
        Context context = this.c;
        if (i == 1) {
            hc8 hc8Var = new hc8(context);
            hc8Var.setFocusable(true);
            hc8Var.a = gl.M(0.0f);
            return new eb9(hc8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new eb9(new sb(b, context, this));
        }
        if (i == 4) {
            j22Var.getClass();
            return new eb9(new t62(this, context));
        }
        if (i == 5) {
            return new eb9(new View(context));
        }
        byte b2 = 17;
        if (i == 7) {
            jv4 jv4Var = new jv4(context, j22Var.N2);
            jv4Var.setLayoutParams(new lc9(-1, gl.M(400.0f)));
            jv4Var.setGravity(17);
            jv4Var.isClickable();
            jv4Var.b.setOnClickListener(new ri3(new s52(chatAttachAlertPhotoLayout, (byte) 6), (byte) 21));
            jv4Var.a.setOnClickListener(new ri3(new s52(chatAttachAlertPhotoLayout, (byte) 7), (byte) 22));
            jv4Var.c.setOnClickListener(new pf3(jv4Var, new wf2(this, (byte) 18), b2));
            return new eb9(jv4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new lc9(-1, gl.M(56.0f)));
            o51 o51Var = new o51(atbVar, context, true);
            o51Var.setUseWrapContent(true);
            o51Var.f();
            o51Var.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new zn2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ue6.M0(2131750434, null));
            o51Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(o51Var, vxe.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new eb9(frameLayout);
        }
        ic8 ic8Var = new ic8(context);
        ImageView imageView = new ImageView(context);
        ic8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = etb.aa;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView, i2, atbVar, mode);
        ic8Var.addView(imageView, vxe.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        ic8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        cub.s(imageView2, etb.ba, atbVar, mode);
        ic8Var.addView(imageView2, vxe.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        ic8Var.c = textView;
        cub.X(textView, etb.ca, atbVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        ic8Var.addView(textView, vxe.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        ic8Var.d = gl.M(80.0f);
        return new eb9(ic8Var);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        if (zc9Var.a instanceof hc8) {
            this.x.f0.j();
        }
    }
}
