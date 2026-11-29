// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ux8 extends plc {
    public boolean a;
    public final /* synthetic */ aja b;

    public ux8(aja ajaVar) {
        this.b = ajaVar;
    }

    @Override // plc
    public final void a(ArrayList arrayList) {
        aja ajaVar = this.b;
        aj8 aj8Var = ajaVar.w;
        wlc wlcVar = ajaVar.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2 && intValue != 0) {
                arrayList2.add(num);
            }
        }
        int f = f(wlcVar.getCurrentPosition());
        o8b o8bVar = ajaVar.c;
        o8bVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = o8bVar.h;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            t8b t8bVar = (t8b) obj2;
            hashMap.put(Integer.valueOf(t8bVar.a), t8bVar);
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList2.size();
        while (i < size3) {
            Object obj3 = arrayList2.get(i);
            i++;
            Integer num2 = (Integer) obj3;
            num2.getClass();
            t8b t8bVar2 = (t8b) hashMap.get(num2);
            if (t8bVar2 != null) {
                arrayList4.add(t8bVar2);
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        if (f >= 0) {
            int i4 = i(f);
            wlcVar.f(0.0f, i4, i4);
        }
        hm.r(aj8Var);
        hm.d3(aj8Var, 1000L);
    }

    @Override // plc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // plc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // plc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // plc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((t8b) this.b.c.h.get(i - 1)).a;
    }

    @Override // plc
    public final CharSequence g(int i) {
        if (i == 0) {
            return nd6.M0(2131744411, null);
        }
        if (!this.a || i != e() - 1) {
            return ((t8b) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) nd6.M0(2131744432, null));
        do2 do2Var = new do2(R.drawable.poll_add_plus, 0);
        do2Var.H = 0.8f;
        spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // plc
    public final int h(int i) {
        if (this.a && i == e() - 1) {
            return -1;
        }
        return i;
    }

    public final int i(int i) {
        if (i == 0) {
            return 0;
        }
        int c = this.b.c.c(i);
        if (c == -1) {
            return -1;
        }
        return c + 1;
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
    }
}
