package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d0 extends qa9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public o69 h;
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

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // xa9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        if (ub9Var.f == 0) {
            int i2 = i - 1;
            xsb xsbVar = (xsb) ((ArrayList) this.e.get(i2)).get(0);
            int c = xsbVar.e == xrb.Ee ? 0 : xsbVar.c();
            wob wobVar = (wob) ub9Var.a;
            wobVar.a.setText((CharSequence) this.f.get(i2));
            wobVar.b = c;
            wobVar.setWillNotDraw(c == 0);
            wobVar.invalidate();
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View wobVar;
        Context context = this.c;
        if (i != 0) {
            wobVar = new View(context);
            wobVar.setLayoutParams(new gb9(-1, hl.M(56.0f)));
        } else {
            wobVar = new wob(context);
            wobVar.setLayoutParams(new gb9(-1, -2));
        }
        return new ba9(wobVar);
    }
}
