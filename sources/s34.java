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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s34 extends sd9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ s44 G;
    public final n34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public r34 y;

    public s34(s44 s44Var, Context context) {
        this.G = s44Var;
        n34 n34Var = new n34(context, s44Var.d1, new ba2(this, (byte) 25), new kw3(this, (byte) 4), s44Var.a2);
        this.c = n34Var;
        n34Var.setPadding(pl.M(10.0f), 0, pl.M(10.0f), pl.M(5.0f));
        n34Var.setClipToPadding(false);
        n34Var.g3.r = false;
        n34Var.setNestedScrollingEnabled(false);
        n34Var.setDrawSelection(false);
        n34Var.setOnTouchListener(new o34(this, (byte) 0));
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        s44 s44Var = this.G;
        f34 f34Var = s44Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            yd9 adapter = f34Var.getAdapter();
            c34 c34Var = s44Var.S;
            if (adapter != c34Var) {
                f34Var.setAdapter(c34Var);
                this.E = false;
            }
            this.d = 0L;
            s44Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        r34 r34Var = this.y;
        if (r34Var != null) {
            pl.r(r34Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        s44Var.W.d(true);
        r34 r34Var2 = new r34(this);
        this.y = r34Var2;
        pl.f3(r34Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        s44 s44Var = this.G;
        String[] strArr = s44Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        sw6.d0(s44Var.d1).c2(true, str, str2, new jv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // yd9
    public final int b() {
        if (this.d != 0) {
            return this.f.size() + 4;
        }
        ArrayList arrayList = this.h;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.s;
        ArrayList arrayList3 = this.r;
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.E) {
            return this.G.getRecentEmoji().size() + 1;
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
    @Override // yd9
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
            if (i == 1 && this.E && arrayList3.isEmpty() && arrayList2.isEmpty() && arrayList.isEmpty()) {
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

    @Override // yd9
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            bbb bbbVar = (bbb) view;
            if (this.d != 0) {
                bbbVar.a(0, ag6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                bbbVar.a(0, ag6.M0(2131744473, null));
                return;
            } else {
                bbbVar.a(0, ag6.M0(2131744472, null));
                return;
            }
        }
        b44 b44Var = (b44) view;
        b44Var.a = i;
        b44Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        if (this.d != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.E) {
                str = this.G.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((ow6) arrayList2.get(i4)).a : ((ow6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                b44Var.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
            } else {
                b44Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                b44Var.a(null, z);
                if (b44Var.getSpan() == null || b44Var.getSpan().document != document) {
                    b44Var.setSpan(new pm(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                b44Var.a(null, z);
                if (b44Var.getSpan() == null || b44Var.getSpan().getDocumentId() != l.longValue()) {
                    b44Var.setSpan(new pm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                b44Var.a(ux3.f(str3), z);
                b44Var.setSpan(null);
            } else {
                b44Var.a(null, z);
                b44Var.setSpan(null);
            }
            b44Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        b44Var.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
        if (document == null) {
        }
        b44Var.setTag(str4);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        s44 s44Var = this.G;
        hvb hvbVar = s44Var.a2;
        if (i == 0) {
            view = new b44(s44Var.getContext());
        } else if (i == 1) {
            View view2 = new View(s44Var.getContext());
            view2.setLayoutParams(new ge9(-1, s44Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new bbb(s44Var.getContext(), true, false, s44Var.a2, s44Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams ge9Var = new ge9(-1, pl.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(ge9Var);
            view = view3;
        } else if (i != 5) {
            hd hdVar = new hd((byte) 18, s44Var.getContext(), this);
            TextView textView = new TextView(s44Var.getContext());
            tg4.v(16.0f, 2131747891, 1, textView, null);
            int i2 = lvb.Df;
            jwb.X(textView, i2, hvbVar);
            hdVar.addView(textView, j0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(s44Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
            hdVar.addView(imageView, j0f.e(48, 48, 85));
            imageView.setOnClickListener(new g6(this, (byte) 5));
            hdVar.setLayoutParams(new ge9(-1, -2));
            view = hdVar;
        } else {
            View view4 = new View(s44Var.getContext());
            view4.setLayoutParams(new ge9(-1, pl.M(68.0f)));
            view = view4;
        }
        return new dd9(view);
    }
}
