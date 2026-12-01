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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lz2 extends ob9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ oz2 x;

    public lz2(oz2 oz2Var, Context context, ArrayList arrayList, boolean z) {
        Comparator saVar;
        this.x = oz2Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                kz2 kz2Var = (kz2) arrayList.get(i);
                String upperCase = kz2Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(kz2Var);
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
                    kz2 kz2Var2 = new kz2();
                    kz2Var2.a = split[2];
                    kz2Var2.c = split[0];
                    String str = split[1];
                    kz2Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = kz2Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(kz2Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(ve6.D0().y != null ? ve6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            saVar = new vn0(collator, (byte) 0);
        } else {
            saVar = new sa((byte) 9);
        }
        Collections.sort(this.w, saVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new wn0(saVar, (byte) 2));
        }
    }

    @Override // bb9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // bb9
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // ob9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // ob9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // ob9
    public final int R() {
        return this.w.size();
    }

    @Override // ob9
    public final View T(int i, View view) {
        return null;
    }

    @Override // ob9
    public final boolean V(int i, int i2, yc9 yc9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // ob9
    public final void W(int i, int i2, yc9 yc9Var) {
        if (yc9Var.f == 0) {
            kz2 kz2Var = (kz2) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            trb trbVar = (trb) yc9Var.a;
            String str = null;
            CharSequence m = zw3.m(oz2.Z(kz2Var), trbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + kz2Var.c;
            }
            trbVar.c(m, str, false, false);
        }
    }

    @Override // ob9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final kz2 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (kz2) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View Y;
        Context context = this.r;
        if (i != 0) {
            Y = new oq3(context, null);
            Y.setPadding(gl.M(24.0f), gl.M(8.0f), gl.M(24.0f), gl.M(8.0f));
        } else {
            Y = oz2.Y(context);
        }
        return new db9(Y);
    }
}
