package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e0 extends no9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public p89 h;
    public String n;
    public final /* synthetic */ ThemeEditorView.EditorAlert r;

    public e0(ThemeEditorView.EditorAlert editorAlert, Context context) {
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

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // to9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        if (pp9Var.f == 0) {
            int i2 = i - 1;
            ssd ssdVar = (ssd) ((ArrayList) this.e.get(i2)).get(0);
            int c = ssdVar.e == ord.ye ? 0 : ssdVar.c();
            ood oodVar = (ood) pp9Var.a;
            oodVar.a.setText((CharSequence) this.f.get(i2));
            oodVar.b = c;
            oodVar.setWillNotDraw(c == 0);
            oodVar.invalidate();
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View oodVar;
        Context context = this.c;
        if (i != 0) {
            oodVar = new View(context);
            oodVar.setLayoutParams(new bp9(-1, an.M(56.0f)));
        } else {
            oodVar = new ood(context);
            oodVar.setLayoutParams(new bp9(-1, -2));
        }
        return new yn9(oodVar);
    }
}
