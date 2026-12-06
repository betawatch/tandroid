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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m72 extends kd9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final /* synthetic */ ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final fm0 w = new fm0(this, 5);

    public m72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override // kd9
    public final boolean E(ce9 ce9Var) {
        pw4 pw4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        return (!isEmpty || ((pw4Var = chatAttachAlertPhotoLayout.f1) != null && pw4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30;
    }

    @Override // kd9
    public final String F(int i) {
        ct6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (arrayList.isEmpty()) {
                    pw4 pw4Var = chatAttachAlertPhotoLayout.f1;
                    if (pw4Var != null) {
                        sw4[] sw4VarArr = pw4Var.e;
                        if (sw4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.a(sw4VarArr[0]);
                        }
                    }
                } else {
                    M = (ct6) arrayList.get(0);
                }
            } else {
                pw4 pw4Var2 = chatAttachAlertPhotoLayout.f1;
                if (pw4Var2 != null) {
                    sw4[] sw4VarArr2 = pw4Var2.e;
                    if (sw4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.a(sw4VarArr2[sw4VarArr2.length - 1]);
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
        return fg6.e0(j, true);
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * r3)) - (ce9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight = ce9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = ce9Var.getPaddingTop() + ((int) (ceil % measuredHeight)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // kd9
    public final float H(ce9 ce9Var) {
        byte b = this.x.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (ce9Var.getChildCount() != 0) {
            int measuredHeight = ce9Var.getChildAt(0).getMeasuredHeight();
            if (RecyclerView.S(ce9Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / b) * measuredHeight) - r2.getTop()) / ((ceil * measuredHeight) - (ce9Var.getMeasuredHeight() - r0.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // kd9
    public final void J(ce9 ce9Var) {
        ct6 ct6Var;
        this.s = false;
        int childCount = ce9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ce9Var.getChildAt(i);
            if (childAt instanceof se8) {
                se8 se8Var = (se8) childAt;
                if (se8Var.s && (ct6Var = se8Var.I) != null) {
                    ct6Var.j(se8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // kd9
    public final void K() {
        this.s = true;
    }

    public final md9 L() {
        se8 se8Var = new se8(this.c, this.x.c);
        se8Var.setFastScrollDelegate(new gf1((Object) this, (byte) 17));
        se8Var.setDelegate(new l11((Object) this, (Object) se8Var, (byte) 26));
        return new md9(se8Var);
    }

    public final ct6 M(int i) {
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

    @Override // ie9
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        m72 m72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == m72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == m72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            pw4 pw4Var = chatAttachAlertPhotoLayout.f1;
            if (pw4Var != null) {
                i += pw4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
            this.f = true;
            i++;
        }
        if (this == m72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        m72 m72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == m72Var) {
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
                if (this == m72Var || i != this.n - 1) {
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
        if (this == m72Var) {
        }
        if (!z) {
        }
    }

    @Override // ie9
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            chatAttachAlertPhotoLayout.T.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) && chatAttachAlertPhotoLayout.H0) ? 4 : 0);
        }
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        m72 m72Var = chatAttachAlertPhotoLayout.S;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((me8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((rw4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                    return;
                }
                return;
            } else {
                ne8 ne8Var = (ne8) view;
                ne8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                ne8Var.setType((z && chatAttachAlertPhotoLayout.a1 && i == 0) ? 0 : 1);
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
        se8 se8Var = (se8) view;
        if (this == m72Var) {
            se8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            se8Var.setIsVertical(chatAttachAlertPhotoLayout.L.o);
        }
        if (b32Var.Z1 != 0 || b32Var.c2 || b32Var.I0) {
            se8Var.getCheckBox().setVisibility(8);
        } else {
            se8Var.getCheckBox().setVisibility(0);
        }
        ct6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 == null) {
            return;
        }
        int i3 = t0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        se8Var.e(t0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, i == b() - 1, b32Var != null && b32Var.o1);
        if ((b32Var.k1 instanceof gw1) && b32Var.X2) {
            se8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            se8Var.c(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            se8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.J0 || t0.b) {
            se8Var.setAlpha(1.0f);
        } else {
            se8Var.setAlpha(0.3f);
        }
        se8Var.setUnderColor(b32Var.f4);
        se8Var.getImageView().setTag(Integer.valueOf(i));
        se8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this != m72Var || (N != 0 && N != chatAttachAlertPhotoLayout.Y0 - 1)) {
            se8Var.setClipToOutline(false);
            se8Var.setOutlineProvider(null);
        } else {
            se8Var.setOutlineProvider(this.w);
            se8Var.setClipToOutline(true);
            se8Var.invalidateOutline();
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        nvb nvbVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return L();
            }
            md9 md9Var = (md9) arrayList.get(0);
            arrayList.remove(0);
            return md9Var;
        }
        Context context = this.c;
        if (i == 1) {
            me8 me8Var = new me8(context);
            me8Var.setFocusable(true);
            me8Var.a = ul.M(0.0f);
            return new md9(me8Var);
        }
        byte b = 5;
        if (i == 2) {
            return new md9(new vb(b, context, this));
        }
        if (i == 4) {
            b32Var.getClass();
            return new md9(new l72(this, context));
        }
        if (i == 5) {
            return new md9(new View(context));
        }
        if (i == 7) {
            rw4 rw4Var = new rw4(context, b32Var.N2);
            rw4Var.setLayoutParams(new qe9(-1, ul.M(400.0f)));
            rw4Var.setGravity(17);
            rw4Var.isClickable();
            rw4Var.b.setOnClickListener(new qj3(new k62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 21));
            rw4Var.a.setOnClickListener(new qj3(new k62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 22));
            byte b2 = 18;
            rw4Var.c.setOnClickListener(new og3(rw4Var, new og2(this, b2), b2));
            return new md9(rw4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new qe9(-1, ul.M(56.0f)));
            g61 g61Var = new g61(nvbVar, context, true);
            g61Var.setUseWrapContent(true);
            g61Var.f();
            g61Var.setPadding(ul.M(28.0f), 0, ul.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new ro2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fg6.M0(2131750435, null));
            g61Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(g61Var, n0f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new md9(frameLayout);
        }
        ne8 ne8Var = new ne8(context);
        ImageView imageView = new ImageView(context);
        ne8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = svb.aa;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView, i2, nvbVar, mode);
        ne8Var.addView(imageView, n0f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        ne8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        qwb.s(imageView2, svb.ba, nvbVar, mode);
        ne8Var.addView(imageView2, n0f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        ne8Var.c = textView;
        qwb.X(textView, svb.ca, nvbVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        ne8Var.addView(textView, n0f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        ne8Var.d = ul.M(80.0f);
        return new md9(ne8Var);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        if (ef9Var.a instanceof me8) {
            this.x.f0.j();
        }
    }
}
