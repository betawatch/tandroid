// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h14 extends z79 {
    public boolean H;
    public boolean I;
    public final /* synthetic */ d24 J;
    public final e14 c;
    public long d;
    public uzc e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public zq3 y;

    public h14(d24 d24Var, Context context) {
        this.J = d24Var;
        e14 e14Var = new e14(context, d24Var.g1, new i82(this, (byte) 25), new ur3(this, (byte) 6), d24Var.d2);
        this.c = e14Var;
        e14Var.setPadding(pm.M(10.0f), 0, pm.M(10.0f), pm.M(5.0f));
        e14Var.setClipToPadding(false);
        e14Var.j3.r = false;
        e14Var.setNestedScrollingEnabled(false);
        e14Var.setDrawSelection(false);
        e14Var.setOnTouchListener(new f14(this, (byte) 0));
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        d24 d24Var = this.J;
        w04 w04Var = d24Var.T;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            d89 adapter = w04Var.getAdapter();
            u04 u04Var = d24Var.V;
            if (adapter != u04Var) {
                w04Var.setAdapter(u04Var);
                this.H = false;
            }
            this.d = 0L;
            d24Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        zq3 zq3Var = this.y;
        if (zq3Var != null) {
            pm.r(zq3Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.I = false;
        d24Var.c0.d(true);
        zq3 zq3Var2 = new zq3(this, (byte) 6);
        this.y = zq3Var2;
        pm.i3(zq3Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        d24 d24Var = this.J;
        String[] strArr = d24Var.a1;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        ut6.e0(d24Var.g1).d2(true, str, str2, new mv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // d89
    public final int b() {
        if (this.d != 0) {
            return this.f.size() + 4;
        }
        ArrayList arrayList = this.h;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.s;
        ArrayList arrayList3 = this.r;
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.H) {
            return this.J.getRecentEmoji().size() + 1;
        }
        int i = 2;
        if (arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
            return 2;
        }
        if (!arrayList2.isEmpty()) {
            i = 3;
        } else if (arrayList.isEmpty()) {
            i = 1;
        }
        int size = arrayList.size() + i;
        if (arrayList3.isEmpty()) {
            return size;
        }
        return arrayList3.size() + size + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
    
        if (r7 == 2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x004f, code lost:
    
        if (r7 == 1) goto L44;
     */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2 = 2;
        if (this.d != 0) {
            if (i != 0) {
                if (i == 1) {
                    return 4;
                }
                if (i != 2) {
                    return i == b() - 1 ? 5 : 0;
                }
                return 3;
            }
            return 1;
        }
        if (i != 0) {
            ArrayList arrayList = this.s;
            ArrayList arrayList2 = this.r;
            ArrayList arrayList3 = this.h;
            if (i == 1 && this.H && arrayList3.isEmpty() && arrayList2.isEmpty() && arrayList.isEmpty()) {
                return 2;
            }
            if (arrayList.isEmpty()) {
                if (!arrayList3.isEmpty()) {
                }
                if (arrayList2.isEmpty()) {
                    return 0;
                }
                if (!arrayList.isEmpty()) {
                    i2 = 3;
                } else if (arrayList3.isEmpty()) {
                    i2 = 1;
                }
                if (i != arrayList3.size() + i2) {
                    return 0;
                }
            } else if (i == 1) {
                return 4;
            }
            return 3;
        }
        return 1;
    }

    @Override // d89
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        String str;
        String str2;
        dsb dsbVar;
        String str3;
        String str4;
        Long l;
        int i2 = z89Var.f;
        View view = z89Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            n1b n1bVar = (n1b) view;
            if (this.d != 0) {
                n1bVar.a(0, md6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                n1bVar.a(0, md6.M0(2131744258, null));
                return;
            } else {
                n1bVar.a(0, md6.M0(2131744257, null));
                return;
            }
        }
        o14 o14Var = (o14) view;
        o14Var.a = i;
        o14Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        d24 d24Var = this.J;
        if (j != 0) {
            dsbVar = (dsb) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.H) {
                str = d24Var.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((qt6) arrayList2.get(i4)).a : ((qt6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
                str2 = str;
                z = false;
            }
            dsbVar = null;
        }
        if (str != null && str.startsWith("animated_")) {
            try {
                l = Long.valueOf(Long.parseLong(str.substring(9)));
                str4 = null;
                str3 = null;
            } catch (Exception unused) {
            }
            if (dsbVar == null || l != null) {
                o14Var.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
            } else {
                o14Var.setPadding(0, 0, 0, 0);
            }
            if (dsbVar == null) {
                o14Var.a(null, z);
                if (o14Var.getSpan() == null || o14Var.getSpan().document != dsbVar) {
                    o14Var.b(new pn(dsbVar, (Paint.FontMetricsInt) null), d24Var.c);
                }
            } else if (l != null) {
                o14Var.a(null, z);
                if (o14Var.getSpan() == null || o14Var.getSpan().getDocumentId() != l.longValue()) {
                    o14Var.b(new pn(l.longValue(), (Paint.FontMetricsInt) null), d24Var.c);
                }
            } else if (str3 != null) {
                o14Var.a(lw3.f(str3), z);
                o14Var.b(null, d24Var.c);
            } else {
                o14Var.a(null, z);
                o14Var.b(null, d24Var.c);
            }
            o14Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (dsbVar == null) {
        }
        o14Var.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
        if (dsbVar == null) {
        }
        o14Var.setTag(str4);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        d24 d24Var = this.J;
        ave aveVar = d24Var.d2;
        if (i == 0) {
            view = new o14(d24Var.getContext());
        } else if (i == 1) {
            View view2 = new View(d24Var.getContext());
            view2.setLayoutParams(new l89(-1, d24Var.f1));
            view = view2;
        } else if (i == 3) {
            view = new n1b(d24Var.getContext(), true, false, d24Var.d2, d24Var.l2);
        } else if (i == 4) {
            ViewGroup.LayoutParams l89Var = new l89(-1, pm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(l89Var);
            view = view3;
        } else if (i != 5) {
            ke keVar = new ke((byte) 19, d24Var.getContext(), this);
            TextView textView = new TextView(d24Var.getContext());
            vd4.v(16.0f, 2131747749, 1, textView, null);
            int i2 = eve.xf;
            fwe.X(textView, i2, aveVar);
            keVar.addView(textView, f2i.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(d24Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            fwe.s(imageView, i2, aveVar, PorterDuff.Mode.MULTIPLY);
            keVar.addView(imageView, f2i.e(48, 48, 85));
            imageView.setOnClickListener(new i6(this, (byte) 5));
            keVar.setLayoutParams(new l89(-1, -2));
            view = keVar;
        } else {
            View view4 = new View(d24Var.getContext());
            view4.setLayoutParams(new l89(-1, pm.M(68.0f)));
            view = view4;
        }
        return new k79(view);
    }
}
