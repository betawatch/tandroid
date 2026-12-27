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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j84 extends no9 {
    public boolean H;
    public boolean I;
    public final /* synthetic */ j94 J;
    public final e84 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public i84 y;

    public j84(j94 j94Var, Context context) {
        this.J = j94Var;
        e84 e84Var = new e84(context, j94Var.g1, new hc2(this, (byte) 25), new ux3(this, (byte) 6), j94Var.d2);
        this.c = e84Var;
        e84Var.setPadding(an.M(10.0f), 0, an.M(10.0f), an.M(5.0f));
        e84Var.setClipToPadding(false);
        e84Var.j3.r = false;
        e84Var.setNestedScrollingEnabled(false);
        e84Var.setDrawSelection(false);
        e84Var.setOnTouchListener(new f84(this, (byte) 0));
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        j94 j94Var = this.J;
        w74 w74Var = j94Var.T;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            to9 adapter = w74Var.getAdapter();
            u74 u74Var = j94Var.V;
            if (adapter != u74Var) {
                w74Var.setAdapter(u74Var);
                this.H = false;
            }
            this.d = 0L;
            j94Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        i84 i84Var = this.y;
        if (i84Var != null) {
            an.r(i84Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.I = false;
        j94Var.c0.d(true);
        i84 i84Var2 = new i84(this);
        this.y = i84Var2;
        an.i3(i84Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        j94 j94Var = this.J;
        String[] strArr = j94Var.a1;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        q57.e0(j94Var.g1).d2(true, str, str2, new bx0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // to9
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
    @Override // to9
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

    @Override // to9
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            dnb dnbVar = (dnb) view;
            if (this.d != 0) {
                dnbVar.a(0, qo6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                dnbVar.a(0, qo6.M0(2131744328, null));
                return;
            } else {
                dnbVar.a(0, qo6.M0(2131744327, null));
                return;
            }
        }
        s84 s84Var = (s84) view;
        s84Var.a = i;
        s84Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        j94 j94Var = this.J;
        if (j != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.H) {
                str = j94Var.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((m57) arrayList2.get(i4)).a : ((m57) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
                str2 = str;
                z = false;
            }
            document = null;
        }
        if (str != null && str.startsWith("animated_")) {
            try {
                l = Long.valueOf(Long.parseLong(str.substring(9)));
                str4 = null;
                str3 = null;
            } catch (Exception unused) {
            }
            if (document == null || l != null) {
                s84Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
            } else {
                s84Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                s84Var.a(null, z);
                if (s84Var.getSpan() == null || s84Var.getSpan().document != document) {
                    s84Var.b(new ao(document, (Paint.FontMetricsInt) null), j94Var.c);
                }
            } else if (l != null) {
                s84Var.a(null, z);
                if (s84Var.getSpan() == null || s84Var.getSpan().getDocumentId() != l.longValue()) {
                    s84Var.b(new ao(l.longValue(), (Paint.FontMetricsInt) null), j94Var.c);
                }
            } else if (str3 != null) {
                s84Var.a(p24.f(str3), z);
                s84Var.b(null, j94Var.c);
            } else {
                s84Var.a(null, z);
                s84Var.b(null, j94Var.c);
            }
            s84Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        s84Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        if (document == null) {
        }
        s84Var.setTag(str4);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        j94 j94Var = this.J;
        krd krdVar = j94Var.d2;
        if (i == 0) {
            view = new s84(j94Var.getContext());
        } else if (i == 1) {
            View view2 = new View(j94Var.getContext());
            view2.setLayoutParams(new bp9(-1, j94Var.f1));
            view = view2;
        } else if (i == 3) {
            view = new dnb(j94Var.getContext(), true, false, j94Var.d2, j94Var.l2);
        } else if (i == 4) {
            ViewGroup.LayoutParams bp9Var = new bp9(-1, an.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(bp9Var);
            view = view3;
        } else if (i != 5) {
            me meVar = new me((byte) 18, j94Var.getContext(), this);
            TextView textView = new TextView(j94Var.getContext());
            kl4.u(16.0f, 2131747782, 1, textView, null);
            int i2 = ord.xf;
            qsd.X(textView, i2, krdVar);
            meVar.addView(textView, tzg.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(j94Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            qsd.s(imageView, i2, krdVar, PorterDuff.Mode.MULTIPLY);
            meVar.addView(imageView, tzg.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            meVar.setLayoutParams(new bp9(-1, -2));
            view = meVar;
        } else {
            View view4 = new View(j94Var.getContext());
            view4.setLayoutParams(new bp9(-1, an.M(68.0f)));
            view = view4;
        }
        return new yn9(view);
    }
}
