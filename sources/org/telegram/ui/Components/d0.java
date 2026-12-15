package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d0 extends cg9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public iy8 h;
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

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override // ig9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // ig9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        if (eh9Var.f == 0) {
            int i2 = i - 1;
            gzb gzbVar = (gzb) ((ArrayList) this.e.get(i2)).get(0);
            int c = gzbVar.e == cyb.ye ? 0 : gzbVar.c();
            dvb dvbVar = (dvb) eh9Var.a;
            dvbVar.a.setText((CharSequence) this.f.get(i2));
            dvbVar.b = c;
            dvbVar.setWillNotDraw(c == 0);
            dvbVar.invalidate();
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View dvbVar;
        Context context = this.c;
        if (i != 0) {
            dvbVar = new View(context);
            dvbVar.setLayoutParams(new qg9(-1, bm.M(56.0f)));
        } else {
            dvbVar = new dvb(context);
            dvbVar.setLayoutParams(new qg9(-1, -2));
        }
        return new nf9(dvbVar);
    }
}
