package org.jni_zero;

import org.jni_zero.JniTypeToken;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public interface JniUniquePtr<T extends JniTypeToken> extends JniPtr<T> {
    void destroy();
}
