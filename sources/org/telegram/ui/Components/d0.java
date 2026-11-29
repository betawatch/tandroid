package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d0 extends t99 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public p59 h;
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

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // aa9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        if (xa9Var.f == 0) {
            int i2 = i - 1;
            csb csbVar = (csb) ((ArrayList) this.e.get(i2)).get(0);
            int c = csbVar.e == brb.Ee ? 0 : csbVar.c();
            aob aobVar = (aob) xa9Var.a;
            aobVar.a.setText((CharSequence) this.f.get(i2));
            aobVar.b = c;
            aobVar.setWillNotDraw(c == 0);
            aobVar.invalidate();
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View aobVar;
        Context context = this.c;
        if (i != 0) {
            aobVar = new View(context);
            aobVar.setLayoutParams(new ja9(-1, hm.L(56.0f)));
        } else {
            aobVar = new aob(context);
            aobVar.setLayoutParams(new ja9(-1, -2));
        }
        return new e99(aobVar);
    }
}
