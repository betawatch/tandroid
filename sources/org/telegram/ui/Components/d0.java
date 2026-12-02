package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class d0 extends tb9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public z39 h;
    public String n;
    public final /* synthetic */ ThemeEditorView.EditorAlert r;

    public d0(ThemeEditorView.EditorAlert editorAlert, Context context) {
        this.r = editorAlert;
        this.c = context;
    }

    public static CharSequence E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String trim = str.trim();
        String lowerCase = trim.toLowerCase();
        int i = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(str2, i);
            if (indexOf == -1) {
                break;
            }
            int length = str2.length() + indexOf;
            if (i != 0) {
                if (i != indexOf + 1) {
                    spannableStringBuilder.append((CharSequence) trim.substring(i, indexOf));
                }
            } else if (indexOf != 0) {
                spannableStringBuilder.append((CharSequence) trim.substring(0, indexOf));
            }
            String substring = trim.substring(indexOf, Math.min(trim.length(), length));
            if (substring.startsWith(" ")) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            String trim2 = substring.trim();
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) trim2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-11697229), length2, trim2.length() + length2, 33);
            i = length;
        }
        if (i != -1 && i < trim.length()) {
            spannableStringBuilder.append((CharSequence) trim.substring(i));
        }
        return spannableStringBuilder;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // cc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        if (zc9Var.f == 0) {
            int i2 = i - 1;
            eub eubVar = (eub) ((ArrayList) this.e.get(i2)).get(0);
            int c = eubVar.e == etb.Ee ? 0 : eubVar.c();
            eqb eqbVar = (eqb) zc9Var.a;
            eqbVar.a.setText((CharSequence) this.f.get(i2));
            eqbVar.b = c;
            eqbVar.setWillNotDraw(c == 0);
            eqbVar.invalidate();
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View eqbVar;
        Context context = this.c;
        if (i != 0) {
            eqbVar = new View(context);
            eqbVar.setLayoutParams(new lc9(-1, gl.M(56.0f)));
        } else {
            eqbVar = new eqb(context);
            eqbVar.setLayoutParams(new lc9(-1, -2));
        }
        return new eb9(eqbVar);
    }
}
