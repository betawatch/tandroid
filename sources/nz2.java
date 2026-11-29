// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nz2 extends p99 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ qz2 x;

    public nz2(qz2 qz2Var, Context context, ArrayList arrayList, boolean z) {
        Comparator taVar;
        this.x = qz2Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                mz2 mz2Var = (mz2) arrayList.get(i);
                String upperCase = mz2Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(mz2Var);
            }
        } else {
            try {
                InputStream open = a.b.getResources().getAssets().open("countries.txt");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    String[] split = readLine.split(";");
                    mz2 mz2Var2 = new mz2();
                    mz2Var2.a = split[2];
                    mz2Var2.c = split[0];
                    String str = split[1];
                    mz2Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = mz2Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(mz2Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(nd6.D0().y != null ? nd6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            taVar = new ko0(collator, (byte) 0);
        } else {
            taVar = new ta((byte) 9);
        }
        Collections.sort(this.w, taVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new lo0(taVar, (byte) 2));
        }
    }

    @Override // c99
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // c99
    public final void G(u99 u99Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // p99
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // p99
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // p99
    public final int R() {
        return this.w.size();
    }

    @Override // p99
    public final View T(int i, View view) {
        return null;
    }

    @Override // p99
    public final boolean V(int i, int i2, xa9 xa9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // p99
    public final void W(int i, int i2, xa9 xa9Var) {
        if (xa9Var.f == 0) {
            mz2 mz2Var = (mz2) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            rpb rpbVar = (rpb) xa9Var.a;
            String str = null;
            CharSequence m = uw3.m(qz2.a0(mz2Var), rpbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + mz2Var.c;
            }
            rpbVar.c(m, str, false, false);
        }
    }

    @Override // p99
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final mz2 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (mz2) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View Z;
        Context context = this.r;
        if (i != 0) {
            Z = new oq3(context, null);
            Z.setPadding(hm.L(24.0f), hm.L(8.0f), hm.L(24.0f), hm.L(8.0f));
        } else {
            Z = qz2.Z(context);
        }
        return new e99(Z);
    }
}
