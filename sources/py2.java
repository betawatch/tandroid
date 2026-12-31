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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class py2 extends mb9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ sy2 x;

    public py2(sy2 sy2Var, Context context, ArrayList arrayList, boolean z) {
        Comparator waVar;
        this.x = sy2Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                oy2 oy2Var = (oy2) arrayList.get(i);
                String upperCase = oy2Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(oy2Var);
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
                    oy2 oy2Var2 = new oy2();
                    oy2Var2.a = split[2];
                    oy2Var2.c = split[0];
                    String str = split[1];
                    oy2Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = oy2Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(oy2Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(rf6.D0().y != null ? rf6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            waVar = new cp0(collator, (byte) 0);
        } else {
            waVar = new wa((byte) 9);
        }
        Collections.sort(this.w, waVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new dp0(waVar, (byte) 2));
        }
    }

    @Override // za9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // mb9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // mb9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // mb9
    public final int R() {
        return this.w.size();
    }

    @Override // mb9
    public final View T(int i, View view) {
        return null;
    }

    @Override // mb9
    public final boolean V(int i, int i2, rc9 rc9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // mb9
    public final void W(int i, int i2, rc9 rc9Var) {
        if (rc9Var.f == 0) {
            oy2 oy2Var = (oy2) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            pte pteVar = (pte) rc9Var.a;
            String str = null;
            CharSequence m = wx3.m(sy2.f0(oy2Var), pteVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + oy2Var.c;
            }
            pteVar.c(m, str, false, false);
        }
    }

    @Override // mb9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final oy2 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (oy2) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View e0;
        Context context = this.r;
        if (i != 0) {
            e0 = new hr3(context, null);
            e0.setPadding(pm.M(24.0f), pm.M(8.0f), pm.M(24.0f), pm.M(8.0f));
        } else {
            e0 = sy2.e0(context);
        }
        return new bb9(e0);
    }
}
