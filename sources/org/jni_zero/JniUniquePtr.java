package org.jni_zero;

import org.jni_zero.JniTypeToken;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public interface JniUniquePtr<T extends JniTypeToken> extends JniPtr<T> {
    void destroy();
}
