// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s82 extends bh9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public Object e;
    public Object f;
    public final /* synthetic */ Object h;

    public s82(u82 u82Var, Context context) {
        this.c = (byte) 0;
        this.h = u82Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                if (ci9Var.f == 0) {
                    break;
                }
                break;
            default:
                int i = ci9Var.f;
                if (i == 1 || i == 3) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gh9
    public final int b() {
        switch (this.c) {
            case 0:
                return ((ArrayList) this.e).size() + 2;
            default:
                return ((iy3) this.h).w;
        }
    }

    @Override // gh9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i != 0) {
                    if (i == b() - 1) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                iy3 iy3Var = (iy3) this.h;
                if (i == 0) {
                    break;
                } else if (i == iy3Var.h) {
                    break;
                } else if (i != iy3Var.s) {
                }
                break;
        }
        return 2;
    }

    @Override // gh9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((u82) this.h).e0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        byte b = this.c;
        Object obj = null;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                if (ci9Var.f == 0) {
                    eb9 eb9Var = (eb9) ci9Var.a;
                    boolean z = i != b() + (-2);
                    ArrayList arrayList = (ArrayList) this.e;
                    int i2 = i - 1;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        obj = arrayList.get(i2);
                    }
                    if (obj instanceof ib9) {
                        ib9 ib9Var = (ib9) obj;
                        eb9Var.a(ib9Var, (String) this.f, z);
                        eb9Var.d.a(((u82) obj2).Q.contains(Integer.valueOf(ib9Var.a)), false);
                        break;
                    }
                }
                break;
            default:
                iy3 iy3Var = (iy3) obj2;
                int i3 = ci9Var.f;
                View view = ci9Var.a;
                if (i3 == 0) {
                    fje fjeVar = (fje) view;
                    if (i == iy3Var.s) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i4 = iy3Var.x;
                        if (i4 == 0) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131751135, null));
                        } else if (i4 == 1) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131751134, null));
                        }
                        if (apa.q.length() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) nm.X2(fj6.M0(2131742182, null)));
                        }
                        fjeVar.setText(spannableStringBuilder);
                        break;
                    }
                } else if (i3 == 1) {
                    pie pieVar = (pie) view;
                    pieVar.g(-1, yle.k6);
                    if (((Drawable) this.e) == null) {
                        Context context = this.d;
                        this.e = context.getResources().getDrawable(R.drawable.poll_add_circle);
                        this.f = context.getResources().getDrawable(R.drawable.poll_add_plus);
                    }
                    Drawable drawable = (Drawable) this.e;
                    Drawable drawable2 = (Drawable) this.f;
                    int i5 = yle.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    ane.x(pieVar, drawable, i5, null, mode);
                    ane.x(pieVar, drawable2, yle.e7, null, mode);
                    pieVar.p(fj6.M0(2131745191, null), new wo2(drawable, drawable2), iy3Var.n != -1);
                    pieVar.getImageView().setPadding(0, nm.M(7.0f), 0, 0);
                    break;
                } else if (i3 == 3) {
                    sj5 sj5Var = (sj5) view;
                    Long l = (Long) iy3Var.e.get(i - iy3Var.n);
                    long longValue = l.longValue();
                    if (!gj3.D(longValue)) {
                        sj5Var.e(iy3Var.getMessagesController().O0(Long.valueOf(-longValue)), null, null, i != iy3Var.r - 1);
                        break;
                    } else {
                        sj5Var.e(iy3Var.getMessagesController().b2(l), null, null, i != iy3Var.r - 1);
                        break;
                    }
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View eb9Var;
        FrameLayout frameLayout;
        byte b = this.c;
        Context context = this.d;
        Object obj = this.h;
        switch (b) {
            case 0:
                if (i == 0) {
                    eb9Var = new eb9(((u82) obj).c, context, false);
                } else if (i != 1) {
                    eb9Var = new View(context);
                    eb9Var.setTag(-33024);
                } else {
                    eb9Var = new View(context);
                    eb9Var.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                    eb9Var.setTag(-33024);
                }
                return new mg9(eb9Var);
            default:
                iy3 iy3Var = (iy3) obj;
                if (i == 0) {
                    FrameLayout fjeVar = new fje(context);
                    ane.Z(fjeVar, context, R.drawable.greydivider_bottom, yle.V6);
                    frameLayout = fjeVar;
                } else if (i != 1) {
                    byte b2 = 2;
                    if (i != 2) {
                        FrameLayout sj5Var = new sj5(context, 0, 0, false);
                        ImageView l = sh4.l(context, R.drawable.list_reorder);
                        l.setScaleType(ImageView.ScaleType.CENTER);
                        sj5Var.setTag(R.id.object_tag, l);
                        sj5Var.addView(l, euh.d(40, -1.0f, (fj6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                        l.setOnTouchListener(new f8(this, sj5Var, b2));
                        ane.s(l, yle.V8, null, PorterDuff.Mode.MULTIPLY);
                        frameLayout = sj5Var;
                    } else {
                        hy3 hy3Var = new hy3(iy3Var, context);
                        iy3Var.f = hy3Var;
                        frameLayout = hy3Var;
                    }
                } else {
                    FrameLayout pieVar = new pie(context);
                    ane.h(yle.X5, null, pieVar);
                    frameLayout = pieVar;
                }
                return new mg9(frameLayout);
        }
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        switch (this.c) {
            case 1:
                int i = ci9Var.f;
                if (i == 3 || i == 1) {
                    ane.h(yle.X5, null, ci9Var.a);
                    break;
                }
                break;
        }
    }

    public s82(iy3 iy3Var, Context context) {
        this.c = (byte) 1;
        this.h = iy3Var;
        this.d = context;
    }
}
