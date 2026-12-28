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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r82 extends jf9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public Object e;
    public Object f;
    public final /* synthetic */ Object h;

    public r82(t82 t82Var, Context context) {
        this.c = (byte) 0;
        this.h = t82Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                if (kg9Var.f == 0) {
                    break;
                }
                break;
            default:
                int i = kg9Var.f;
                if (i == 1 || i == 3) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // of9
    public final int b() {
        switch (this.c) {
            case 0:
                return ((ArrayList) this.e).size() + 2;
            default:
                return ((hy3) this.h).w;
        }
    }

    @Override // of9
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
                hy3 hy3Var = (hy3) this.h;
                if (i == 0) {
                    break;
                } else if (i == hy3Var.h) {
                    break;
                } else if (i != hy3Var.s) {
                }
                break;
        }
        return 2;
    }

    @Override // of9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((t82) this.h).e0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        byte b = this.c;
        Object obj = null;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                if (kg9Var.f == 0) {
                    l99 l99Var = (l99) kg9Var.a;
                    boolean z = i != b() + (-2);
                    ArrayList arrayList = (ArrayList) this.e;
                    int i2 = i - 1;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        obj = arrayList.get(i2);
                    }
                    if (obj instanceof p99) {
                        p99 p99Var = (p99) obj;
                        l99Var.a(p99Var, (String) this.f, z);
                        l99Var.d.a(((t82) obj2).Q.contains(Integer.valueOf(p99Var.a)), false);
                        break;
                    }
                }
                break;
            default:
                hy3 hy3Var = (hy3) obj2;
                int i3 = kg9Var.f;
                View view = kg9Var.a;
                if (i3 == 0) {
                    jge jgeVar = (jge) view;
                    if (i == hy3Var.s) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i4 = hy3Var.x;
                        if (i4 == 0) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131751135, null));
                        } else if (i4 == 1) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131751134, null));
                        }
                        if (fna.q.length() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) nm.X2(ki6.M0(2131742217, null)));
                        }
                        jgeVar.setText(spannableStringBuilder);
                        break;
                    }
                } else if (i3 == 1) {
                    tfe tfeVar = (tfe) view;
                    tfeVar.g(-1, aje.k6);
                    if (((Drawable) this.e) == null) {
                        Context context = this.d;
                        this.e = context.getResources().getDrawable(R.drawable.poll_add_circle);
                        this.f = context.getResources().getDrawable(R.drawable.poll_add_plus);
                    }
                    Drawable drawable = (Drawable) this.e;
                    Drawable drawable2 = (Drawable) this.f;
                    int i5 = aje.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    cke.x(tfeVar, drawable, i5, null, mode);
                    cke.x(tfeVar, drawable2, aje.e7, null, mode);
                    tfeVar.p(ki6.M0(2131745224, null), new vo2(drawable, drawable2), hy3Var.n != -1);
                    tfeVar.getImageView().setPadding(0, nm.M(7.0f), 0, 0);
                    break;
                } else if (i3 == 3) {
                    qj5 qj5Var = (qj5) view;
                    Long l = (Long) hy3Var.e.get(i - hy3Var.n);
                    long longValue = l.longValue();
                    if (!fj3.D(longValue)) {
                        qj5Var.e(hy3Var.getMessagesController().O0(Long.valueOf(-longValue)), null, null, i != hy3Var.r - 1);
                        break;
                    } else {
                        qj5Var.e(hy3Var.getMessagesController().b2(l), null, null, i != hy3Var.r - 1);
                        break;
                    }
                }
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View l99Var;
        FrameLayout frameLayout;
        byte b = this.c;
        Context context = this.d;
        Object obj = this.h;
        switch (b) {
            case 0:
                if (i == 0) {
                    l99Var = new l99(((t82) obj).c, context, false);
                } else if (i != 1) {
                    l99Var = new View(context);
                    l99Var.setTag(-33024);
                } else {
                    l99Var = new View(context);
                    l99Var.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                    l99Var.setTag(-33024);
                }
                return new ue9(l99Var);
            default:
                hy3 hy3Var = (hy3) obj;
                if (i == 0) {
                    FrameLayout jgeVar = new jge(context);
                    cke.Z(jgeVar, context, R.drawable.greydivider_bottom, aje.V6);
                    frameLayout = jgeVar;
                } else if (i != 1) {
                    byte b2 = 2;
                    if (i != 2) {
                        FrameLayout qj5Var = new qj5(context, 0, 0, false);
                        ImageView l = rh4.l(context, R.drawable.list_reorder);
                        l.setScaleType(ImageView.ScaleType.CENTER);
                        qj5Var.setTag(R.id.object_tag, l);
                        qj5Var.addView(l, nqh.d(40, -1.0f, (ki6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                        l.setOnTouchListener(new f8(this, qj5Var, b2));
                        cke.s(l, aje.V8, null, PorterDuff.Mode.MULTIPLY);
                        frameLayout = qj5Var;
                    } else {
                        gy3 gy3Var = new gy3(hy3Var, context);
                        hy3Var.f = gy3Var;
                        frameLayout = gy3Var;
                    }
                } else {
                    FrameLayout tfeVar = new tfe(context);
                    cke.h(aje.X5, null, tfeVar);
                    frameLayout = tfeVar;
                }
                return new ue9(frameLayout);
        }
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        switch (this.c) {
            case 1:
                int i = kg9Var.f;
                if (i == 3 || i == 1) {
                    cke.h(aje.X5, null, kg9Var.a);
                    break;
                }
                break;
        }
    }

    public r82(hy3 hy3Var, Context context) {
        this.c = (byte) 1;
        this.h = hy3Var;
        this.d = context;
    }
}
