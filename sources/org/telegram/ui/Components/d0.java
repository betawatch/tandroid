package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d0 extends fg9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public ly8 h;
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

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override // lg9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // lg9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        if (hh9Var.f == 0) {
            int i2 = i - 1;
            kzb kzbVar = (kzb) ((ArrayList) this.e.get(i2)).get(0);
            int c = kzbVar.e == gyb.ye ? 0 : kzbVar.c();
            hvb hvbVar = (hvb) hh9Var.a;
            hvbVar.a.setText((CharSequence) this.f.get(i2));
            hvbVar.b = c;
            hvbVar.setWillNotDraw(c == 0);
            hvbVar.invalidate();
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View hvbVar;
        Context context = this.c;
        if (i != 0) {
            hvbVar = new View(context);
            hvbVar.setLayoutParams(new tg9(-1, bm.M(56.0f)));
        } else {
            hvbVar = new hvb(context);
            hvbVar.setLayoutParams(new tg9(-1, -2));
        }
        return new qf9(hvbVar);
    }
}
